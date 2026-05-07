package rahulstech.android.weatherapp.ui.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch
import rahulstech.android.weatherapp.setting.SettingsStorage
import rahulstech.android.weatherapp.util.UIState
import rahulstech.weather.repository.DailyWeather
import rahulstech.weather.repository.WeatherRepository
import rahulstech.weather.repository.model.CityModel
import rahulstech.weather.repository.model.DayWeatherModel
import rahulstech.weather.repository.model.HourWeatherModel
import java.time.LocalDate


data class HomeUIState(
    val city: CityModel? = null,
    val hourlyForecast: UIState<List<HourWeatherModel>> = UIState.Idle,
    val dailyForecast: UIState<List<DayWeatherModel>> = UIState.Idle,
)


class HomeViewModel(
    app: Application,
    private val repository: WeatherRepository,
    private val settings: SettingsStorage,
) : AndroidViewModel(app) {


    companion object {
        private const val TAG = "HomeViewModel"
    }

    private val _uiState = MutableStateFlow(HomeUIState())

    val uiState: StateFlow<HomeUIState> = _uiState.asStateFlow()

    private val _cityId = MutableStateFlow<Long?>(null)

    init {

        // fetch daily forecast
        viewModelScope.launch(Dispatchers.IO){
            _cityId
                .flatMapLatest { cityId ->

                    updateDailyWeather(UIState.Loading)

                    if (null == cityId) {
                        flowOf(null)
                    }
                    else {
                        repository.getForecast(cityId)
                    }
                }
                .collectLatest { forecast ->

                }
        }

        // fetch hourly forecast
        viewModelScope.launch(Dispatchers.IO) {
            _cityId
                .flatMapLatest { cityId ->
                    updateHourlyWeather(UIState.Loading)

                    if (cityId == null) {
                        flowOf(emptyList())
                    }
                    else {
                        repository.getForecastHourly(cityId, LocalDate.now())
                    }
                }
                .catch { cause ->
                    updateHourlyWeather(UIState.Error(cause))
                }
                .collectLatest { forecast ->
                    updateHourlyWeather(UIState.Success(forecast))
                }

        }

        viewModelScope.launch(Dispatchers.IO) {
            _cityId
                .flatMapLatest { id ->
                    repository.findCityById(id)
                }
                .flowOn(Dispatchers.IO)
                .collect {
                    _city.value = it
                }
        }
    }

    fun changeCurrentCity(cityId: Long) {
        _cityId.value = if (cityId > 0 ) {
            cityId
        }
        else {
            null
        }
    }



    private fun updateHourlyWeather(
        forecast: UIState<List<HourWeatherModel>>
    ) {
        _uiState.value = _uiState.value.copy(
            hourlyForecast = forecast
        )
    }

    private fun updateDailyWeather(
        forecast: UIState<List<DailyWeather>>
    ) {
        _uiState.value = _uiState.value.copy(
            dailyForecast = forecast
        )
    }
}
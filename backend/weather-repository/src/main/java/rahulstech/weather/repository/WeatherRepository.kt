package rahulstech.weather.repository

import kotlinx.coroutines.flow.Flow
import rahulstech.weather.repository.model.CityModel
import rahulstech.weather.repository.model.DayWeatherModel
import rahulstech.weather.repository.model.HourWeatherModel
import rahulstech.weather.repository.util.Resource
import java.time.LocalDate

interface WeatherRepository {

    suspend fun searchCity(keyword: String?): Flow<Resource<List<CityModel>>>

    suspend fun saveCity(city: CityModel): Flow<Resource<CityModel>>



    @Deprecated(message = "")
    suspend fun getHourlyForecast(cityId: Long, date: LocalDate): Flow<Resource<List<HourWeatherModel>>>

    fun getForecastHourly(cityId: Long, date: LocalDate): Flow<List<HourWeatherModel>>

    suspend fun getForecastForDate(cityId: Long, date: LocalDate): Flow<Resource<DayWeatherModel>>

    suspend fun getForecast(cityId: Long): Flow<Resource<List<DayWeatherModel>>>

    suspend fun findCityById(cityId: Long): Flow<Resource<CityModel>>

    suspend fun getAllSavedCities(): Flow<Resource<List<CityModel>>>

    suspend fun removeCity(cityId: Long): Flow<Resource<CityModel>>
}
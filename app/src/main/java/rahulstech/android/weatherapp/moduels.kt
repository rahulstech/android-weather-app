package rahulstech.android.weatherapp

import android.app.Application
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import rahulstech.android.weatherapp.setting.SettingsStorage
import rahulstech.android.weatherapp.ui.forecast.WeatherForecastViewModel
import rahulstech.android.weatherapp.ui.home.HomeViewModel
import rahulstech.android.weatherapp.ui.search.CitySearchViewModel

val appModule = module {

    single<SettingsStorage> { SettingsStorage(get<Application>()) }

    viewModel { WeatherForecastViewModel(get<Application>(), get()) }

    viewModel { CitySearchViewModel(get<Application>(), get()) }

    viewModel { HomeViewModel(get<Application>(), get(), get()) }
}
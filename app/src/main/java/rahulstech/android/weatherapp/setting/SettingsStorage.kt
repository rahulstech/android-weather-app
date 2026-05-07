package rahulstech.android.weatherapp.setting

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

class SettingsStorage(context: Context) {

    companion object {

        private const val SHARED_PREFERENCE_NAME = "name.shared_preferences.weather"

        private const val KEY_WEATHER_LOCATION_ID = "weather_location_id"

        private const val DEFAULT_LOCATION_ID = "2801268"
    }

    private val sp = context.getSharedPreferences(SHARED_PREFERENCE_NAME, Context.MODE_PRIVATE)

    fun setWeatherLocationId(locationId: Long) {
        edit {
            putLong(KEY_WEATHER_LOCATION_ID, locationId)
        }
    }

    fun getWeatherLocationId(): Long = sp.getLong(KEY_WEATHER_LOCATION_ID, 0)

    private fun edit(action: SharedPreferences.Editor.()-> Unit) {
        sp.edit(true, action)
    }
}
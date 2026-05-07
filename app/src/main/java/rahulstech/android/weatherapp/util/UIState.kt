package rahulstech.android.weatherapp.util
sealed class UIState<out T>() {

    object Idle: UIState<Nothing>()

    object Loading: UIState<Nothing>()
    class Success<T>(val data: T?): UIState<T>()
    class Error(val cause: Throwable? = null): UIState<Nothing>()
}
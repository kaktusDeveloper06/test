package info.hesammontazeri.myapplication1.navigation

sealed class Screen(val rout: String) {
    object Home: Screen("home")
    object Profile: Screen("profile")
}
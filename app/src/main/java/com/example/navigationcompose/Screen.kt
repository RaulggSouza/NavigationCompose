package com.example.navigationcompose

sealed class Screen(val route: String) {
    object Main: Screen("main_screen")
    object Parameter: Screen("parameter_screen")
}
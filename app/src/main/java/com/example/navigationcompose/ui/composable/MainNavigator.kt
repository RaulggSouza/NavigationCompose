package com.example.navigationcompose.ui.composable

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.navigationcompose.Screen
import com.example.navigationcompose.ui.theme.NavigationComposeTheme

@Composable
fun MainNavigator(navHostController: NavHostController, modifier: Modifier) {
    NavHost(
        navController = navHostController,
        startDestination = Screen.Main.route
    ) {
        composable(route = Screen.Main.route) {
            MainScreen(navHostController, modifier = modifier)
        }
        composable(
            route = Screen.Parameter.route + "?current={current_value}", arguments = listOf(
                navArgument(name = "current_value") {
                    type = NavType.StringType
                    nullable = false
                }
            )
        ) {
            ParameterScreen(
                navHostController,
                modifier = modifier,
                currentValue = it.arguments?.getString("current_value")?:""
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainNavigationPreview() {
    NavigationComposeTheme {
        MainNavigator(
            navHostController = rememberNavController(),
            modifier = Modifier
        )
    }
}
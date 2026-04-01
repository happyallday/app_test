package com.chineseocr.app

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.chineseocr.app.ui.screens.CameraScreen
import com.chineseocr.app.ui.screens.InputScreen
import com.chineseocr.app.ui.screens.ResultScreen

sealed class Screen(val route: String) {
    object Input : Screen("input")
    object Camera : Screen("camera/{searchText}") {
        fun createRoute(searchText: String) = "camera/$searchText"
    }
    object Result : Screen("result/{searchText}/{imagePath}") {
        fun createRoute(searchText: String, imagePath: String) = "result/$searchText/$imagePath"
    }
}

@Composable
fun ChineseOCRApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Input.route
    ) {
        composable(Screen.Input.route) {
            InputScreen(navController)
        }

        composable(
            route = Screen.Camera.route,
            arguments = listOf(navArgument("searchText") { type = NavType.StringType })
        ) { backStackEntry ->
            val searchText = backStackEntry.arguments?.getString("searchText") ?: ""
            CameraScreen(navController, searchText)
        }

        composable(
            route = Screen.Result.route,
            arguments = listOf(
                navArgument("searchText") { type = NavType.StringType },
                navArgument("imagePath") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val searchText = backStackEntry.arguments?.getString("searchText") ?: ""
            val imagePath = backStackEntry.arguments?.getString("imagePath") ?: ""
            ResultScreen(navController, searchText, imagePath)
        }
    }
}

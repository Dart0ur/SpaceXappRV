package com.example.spacexapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.spacexapp.ui.detail.RocketDetailScreen
import com.example.spacexapp.ui.list.RocketListScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "rockets") {
        composable("rockets") {
            RocketListScreen(
                onRocketClick = { id -> navController.navigate("rockets/$id") }
            )
        }
        composable(
            route = "rockets/{rocketId}",
            arguments = listOf(navArgument("rocketId") { type = NavType.StringType })
        ) {
            RocketDetailScreen(onBack = { navController.popBackStack() })
        }
    }
}
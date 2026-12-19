package com.example.ecosphereai.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.ecosphereai.screens.CarbonTrackerDetailScreen
import com.example.ecosphereai.screens.EcoQuestDetailScreen
import com.example.ecosphereai.screens.FoodSaverDetailScreen
import com.example.ecosphereai.screens.HomeScreen
import com.example.ecosphereai.screens.ProfileScreen
import com.example.ecosphereai.screens.ScanScreen
import com.example.ecosphereai.screens.Waste2WorthDetailScreen
import com.example.ecosphereai.viewmodel.ActivityViewModel

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object Scan : Screen("scan")
    data object Profile : Screen("profile")
    data object Waste2Worth : Screen("waste_detail")
    data object FoodSaver : Screen("food_detail")
    data object EcoQuest : Screen("ecoquest_detail")
    data object CarbonTracker : Screen("carbon_detail")
}

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: ActivityViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onCardClick = { feature ->
                    when (feature) {
                        "waste" -> navController.navigate(Screen.Waste2Worth.route)
                        "food" -> navController.navigate(Screen.FoodSaver.route)
                        "quest" -> navController.navigate(Screen.EcoQuest.route)
                        "carbon" -> navController.navigate(Screen.CarbonTracker.route)
                        else -> {}
                    }
                },
                viewModel = viewModel
            )
        }
        composable(Screen.Scan.route) {
            ScanScreen()
        }
        composable(Screen.Profile.route) {
            ProfileScreen(viewModel = viewModel)
        }
        composable(Screen.Waste2Worth.route) {
            Waste2WorthDetailScreen(
                onBack = { navController.popBackStack() },
                viewModel = viewModel
            )
        }
        composable(Screen.FoodSaver.route) {
            FoodSaverDetailScreen(
                onBack = { navController.popBackStack() },
                viewModel = viewModel
            )
        }
        composable(Screen.EcoQuest.route) {
            EcoQuestDetailScreen(
                onBack = { navController.popBackStack() },
                viewModel = viewModel
            )
        }
        composable(Screen.CarbonTracker.route) {
            CarbonTrackerDetailScreen(
                onBack = { navController.popBackStack() },
                viewModel = viewModel
            )
        }
    }
}
package com.example.ecosphereai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.ecosphereai.navigation.MainNavigation
import com.example.ecosphereai.ui.theme.EcoSphereAITheme
import com.example.ecosphereai.viewmodel.ActivityViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            EcoSphereAITheme {
                val navController = rememberNavController()
                val activityViewModel: ActivityViewModel = viewModel()

                MainNavigation(
                    navController = navController,
                    viewModel = activityViewModel
                )
            }
        }
    }
}
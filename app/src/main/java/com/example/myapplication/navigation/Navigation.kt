package com.example.myapplication.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myapplication.ui.MainScreen
import com.example.myapplication.ui.RegistrationScreen

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = "registration"
    ) {

        composable("registration") {
            RegistrationScreen(
                onRegister = {
                    navController.navigate("home")
                }
            )
        }

        composable("home") {
            MainScreen()
        }
    }
}

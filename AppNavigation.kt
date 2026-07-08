package com.example.collegeinfoapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.collegeinfoapp.screens.*

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        composable("home") {
            HomeScreen(navController)
        }

        composable("about") {
            AboutScreen(navController)
        }

    }
}
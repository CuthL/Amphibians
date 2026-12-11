package com.example.amphibians.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable

import androidx.navigation.compose.NavHost

import com.example.amphibians.ui.home.HomeDestination
import com.example.amphibians.ui.home.HomeScreen

@Composable
fun AmphibiansNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = HomeDestination.route,
        modifier = modifier
    ) {
        composable(route = HomeDestination.route) {
            HomeScreen()
        }

    }
}

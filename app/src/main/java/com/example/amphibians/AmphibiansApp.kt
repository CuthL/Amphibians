package com.example.amphibians

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.example.amphibians.ui.navigation.AmphibiansNavHost

@Composable
fun AmphibiansApp() {
    AmphibiansNavHost(navController = rememberNavController())
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AmphibiansTopAppBar(title: String, scrollBehavior: TopAppBarScrollBehavior) {
    CenterAlignedTopAppBar(title = { Text(title) }, scrollBehavior = scrollBehavior)
}

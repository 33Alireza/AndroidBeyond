package com.example.androidbeyond.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.androidbeyond.features.Detail.DetailScreen
import com.example.androidbeyond.features.Home.HomeScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController, startDestination = Home
    ) {
        composable<Home> { HomeScreen(navigateToDetailScreen = { navController.navigate(Detail(it)) }) }
        composable<Detail> { DetailScreen(navigateToPreviousScreen = { navController.navigateUp() }) }
    }
}
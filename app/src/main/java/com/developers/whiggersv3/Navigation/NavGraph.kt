package com.developers.whiggersv3.Navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

import com.developers.whiggersv3.Screens.HomeScreen
import com.developers.whiggersv3.Screens.LoginScreen
import com.developers.whiggersv3.Screens.ProfileScreen
import com.developers.whiggersv3.Screens.LocationScreen
import com.developers.whiggersv3.Screens.FavoritesScreen
import com.developers.whiggersv3.Screens.EmailScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "home") {
        composable("login") {
            LoginScreen(navController)
        }
        composable("home") {
            HomeScreen(navController)
        }
        composable("profile") {
            ProfileScreen(navController)
        }
        composable("location") {
            LocationScreen(navController)
        }
        composable("favorites") {
            FavoritesScreen(navController)
        }
        composable("email") {
            EmailScreen(navController)
        }
    }
}

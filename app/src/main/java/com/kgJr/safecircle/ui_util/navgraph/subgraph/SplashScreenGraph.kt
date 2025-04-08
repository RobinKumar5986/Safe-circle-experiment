package com.kgJr.safecircle.ui_util.navgraph.subgraph

import androidx.compose.material3.Text
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.kgJr.safecircle.ui_util.layouts.SplashScreen
import com.kgJr.safecircle.ui_util.navgraph.ApplicationStartUpScreen

fun NavGraphBuilder.splashScreenGraph(navController: NavController) {
    navigation<ApplicationStartUpScreen.SplashScreenRout>(startDestination = ApplicationStartUpScreen.SplashScreen) {
        composable<ApplicationStartUpScreen.SplashScreen> {
            SplashScreen()
        }
    }
}
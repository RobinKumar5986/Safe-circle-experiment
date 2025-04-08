package com.kgJr.safecircle.ui_util.navgraph.subgraph

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.kgJr.safecircle.ui_util.layouts.SplashScreen
import com.kgJr.safecircle.ui_util.navgraph.AuthScreenGraph


fun NavGraphBuilder.authScreenGraph(navController: NavController) {
    navigation<AuthScreenGraph>(startDestination = AuthScreenGraph.LandingScreen) {
        composable<AuthScreenGraph.LandingScreen> {
            SplashScreen()
        }
    }
}

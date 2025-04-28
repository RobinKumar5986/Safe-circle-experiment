package com.kgJr.safecircle.ui_util.navgraph.subgraph

import androidx.compose.material3.Text
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.kgJr.safecircle.ui_util.layouts.RealmScreen
import com.kgJr.safecircle.ui_util.layouts.SplashScreen
import com.kgJr.safecircle.ui_util.navgraph.ApplicationStartUpScreen
import com.kgJr.safecircle.ui_util.navgraph.AuthScreenGraph

fun NavGraphBuilder.splashScreenGraph(navController: NavController) {
    navigation<ApplicationStartUpScreen.SplashScreenRout>(startDestination = ApplicationStartUpScreen.SplashScreen) {
        composable<ApplicationStartUpScreen.SplashScreen> {
            SplashScreen(){ id ->
                if(id == NavScreeId.REALM_SCREEN) {
                    navController.navigate(AuthScreenGraph.RealmScreen)
                }
            }
        }
        composable<AuthScreenGraph.RealmScreen> {
            RealmScreen()
        }
    }
}
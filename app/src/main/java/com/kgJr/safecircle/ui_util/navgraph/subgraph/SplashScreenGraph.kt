package com.kgJr.safecircle.ui_util.navgraph.subgraph

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.kgJr.safecircle.ui_util.layouts.RealmScreen
import com.kgJr.safecircle.ui_util.layouts.SplashScreen
import com.kgJr.safecircle.ui_util.layouts.uiModels.FireStoreScreen
import com.kgJr.safecircle.ui_util.navgraph.ApplicationStartUpScreen
import com.kgJr.safecircle.ui_util.navgraph.AuthScreenGraph

fun NavGraphBuilder.splashScreenGraph(navController: NavController) {
    navigation<ApplicationStartUpScreen.SplashScreenRout>(startDestination = ApplicationStartUpScreen.SplashScreen) {
        composable<ApplicationStartUpScreen.SplashScreen> {
            SplashScreen(){ id ->
                if(id == NavScreeId.REALM_SCREEN) {
                    navController.navigate(AuthScreenGraph.RealmScreen)
                }
                if(id == NavScreeId.FIRE_STORE_SCREEN){
                    navController.navigate(AuthScreenGraph.FireStoreScreen)
                }
            }
        }
        composable<AuthScreenGraph.RealmScreen> {
            RealmScreen()
        }
        composable<AuthScreenGraph.FireStoreScreen>{
            FireStoreScreen()
        }
    }
}
enum class NavScreeId{
    REALM_SCREEN,
    FIRE_STORE_SCREEN
}

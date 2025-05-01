@file:Suppress("IMPLICIT_CAST_TO_ANY")

package com.kgJr.safecircle.ui_util.navgraph
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.kgJr.safecircle.ui_util.navgraph.subgraph.splashScreenGraph

@Composable
fun Graphs(navController: NavHostController = rememberNavController(), modifier: Modifier = Modifier, destination: String) {
    val startDestination = when (destination) {
        "SplashScreen" -> ApplicationStartUpScreen.SplashScreenRout
        "AuthScreenGraphLandingScreen" -> AuthScreenGraph
        else -> ApplicationStartUpScreen.SplashScreenRout
    }
    NavHost(navController = navController, startDestination = startDestination ) {
        splashScreenGraph(navController= navController)
//        authScreenGraph(navController = navController)
    }

}


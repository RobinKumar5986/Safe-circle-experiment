package com.kgJr.safecircle.ui_util.navgraph

import kotlinx.serialization.Serializable

/**
 * @Note: this class contains all the routs of the graph
 * @Note: The first root in any of the this graph map may be for the sub graph startup
 */

sealed interface ApplicationStartUpScreen{

    @Serializable
    data object SplashScreenRout: ApplicationStartUpScreen

    @Serializable
    data object SplashScreen: ApplicationStartUpScreen
}

@Serializable
sealed class AuthScreenGraph {

    @Serializable
    data object LandingScreen: AuthScreenGraph()

    @Serializable
    data object RealmScreen: AuthScreenGraph()

    @Serializable
    data object FireStoreScreen: AuthScreenGraph()
}


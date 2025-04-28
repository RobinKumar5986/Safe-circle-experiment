package com.kgJr.safecircle

import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import com.kgJr.safecircle.ui_util.navgraph.Graphs
import com.kgJr.safecircle.ui_util.theme.SafeCircleTheme
import com.kgJr.safecircle.ui_util.utilFunc.LocationUtils
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
//            enableEdgeToEdge()
            SafeCircleTheme {
                Graphs(destination = "SplashScreen")
            }
        }
    }
}

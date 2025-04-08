package com.kgJr.safecircle.ui_util.layouts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kgJr.safecircle.ui_util.utilFunc.LocationUtils

@Composable
fun SplashScreen() {
    val context = LocalContext.current

    val permissionItems = listOf(
        Triple(
            Icons.Default.LocationOn,
            "Location Permission",
            "Required to access your location even in background"
        ) to {
            LocationUtils.openAppSettings(context)
        }
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF101010))
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 60.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Permissions Required",
                color = Color.White,
                fontSize = 24.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            permissionItems.forEach { (data, onClick) ->
                val (icon, title, desc) = data
                PermissionItemCard(
                    icon = icon,
                    title = title,
                    description = desc,
                    onClick = onClick
                )
            }
        }
    }
}
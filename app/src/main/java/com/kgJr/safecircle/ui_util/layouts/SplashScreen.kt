package com.kgJr.safecircle.ui_util.layouts

import android.annotation.SuppressLint
import android.content.Intent
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.kgJr.safecircle.ui_util.layouts.uiModels.PermissionItemData
import com.kgJr.safecircle.ui_util.navgraph.subgraph.NavScreeId
import com.kgJr.safecircle.ui_util.services.LogService
import com.kgJr.safecircle.ui_util.services.ServiceState
import com.kgJr.safecircle.ui_util.utilFunc.LocationUtils
import com.kgJr.safecircle.ui_util.utilFunc.NotificationUtils

@SuppressLint("SuspiciousIndentation")
@Composable
fun SplashScreen(
    nav: (id: NavScreeId) -> Unit
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    val locationPermissionGranted = remember { mutableStateOf(LocationUtils.isLocationPermissionGranted(context)) }
    val notificationPermissionGranted = remember { mutableStateOf(NotificationUtils.isNotificationPermissionGranted(context)) }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        notificationPermissionGranted.value = isGranted
    }
    // @Note: this is for on resume code (Life cycle controller)
    DisposableEffect(Unit) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                locationPermissionGranted.value = LocationUtils.isLocationPermissionGranted(context)
                notificationPermissionGranted.value = NotificationUtils.isNotificationPermissionGranted(context)
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    // Start LocationService automatically when permissions are granted
  /**
   *  LaunchedEffect(locationPermissionGranted.value, notificationPermissionGranted.value) {
        if (locationPermissionGranted.value && notificationPermissionGranted.value) {
            Log.d("SplashScreen", "Starting LocationService automatically")
            val intent = Intent(context, LocationService::class.java)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(intent)
            } else {
                context.startService(intent)
            }
        }
    }*/

    val permissionItems = listOf(
        PermissionItemData(
            icon = Icons.Default.LocationOn,
            title = "Location Permission",
            description = "Required to access your location even in background",
            isGranted = locationPermissionGranted.value,
            onClick = {
                LocationUtils.openAppSettings(context)
            }
        ),
        PermissionItemData(
            icon = Icons.Default.Notifications,
            title = "Notification Permission",
            description = "Required to send local notifications",
            isGranted = notificationPermissionGranted.value,
            onClick = {
                if (NotificationUtils.isNotificationPermissionRequired()) {
                    notificationPermissionLauncher.launch(NotificationUtils.getNotificationPermission())
                }
            }
        )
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

            permissionItems.forEach { item ->
                PermissionItemCard(
                    icon = item.icon,
                    title = item.title,
                    description = item.description,
                    isGranted = item.isGranted,
                    onClick = item.onClick
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = {
                    Log.d("LoggerService","onClick")
                    val intent = Intent(context, LogService::class.java)
                    intent.action = ServiceState.START.toString()
                    context.startService(intent)
                }
            ) {
                Text("Trigger Logger Service")
            }
            Button(
                onClick = {
                    Log.d("LoggerService","onClick")
                    val intent = Intent(context, LogService::class.java)
                    intent.action = ServiceState.STOP.toString()
                    context.startService(intent)
                }
            ) {
                Text("Stop service")
            }
            Button(
                onClick = {
                    nav(NavScreeId.REALM_SCREEN)
                }
            ) {
                Text("Move to Realm Screen")
            }

            Button(
                onClick = {
                    nav(NavScreeId.FIRE_STORE_SCREEN)
                }
            ) {
                Text("Move to FireStore Screen")
            }
        }
    }
}
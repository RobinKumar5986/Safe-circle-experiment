package com.kgJr.safecircle.ui_util.layouts.uiModels

import androidx.compose.ui.graphics.vector.ImageVector

data class PermissionItemData(
    val icon: ImageVector,
    val title: String,
    val description: String,
    val isGranted: Boolean,
    val onClick: () -> Unit
)

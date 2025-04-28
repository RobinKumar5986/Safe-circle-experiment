package com.kgJr.safecircle.ui_util.layouts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kgJr.safecircle.ui_util.MainViewModel

@Composable
fun RealmScreen() {
    val viewModel: MainViewModel = viewModel()
    val courses = viewModel.courses.collectAsState()

    LazyColumn {
        items(courses.value) { course ->
            Text(text = course.name)
            Text("----------------------------------")
        }

    }
}
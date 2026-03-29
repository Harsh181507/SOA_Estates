package com.example.magnifiapplication.ui.components

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(onRefresh: () -> Unit) {

    val isDark = isSystemInDarkTheme()

    TopAppBar(
        title = {
            Text(
                "Magnifi Space",
                color = if (isDark) Color.White else Color.Black
            )
        },
        actions = {
            IconButton(onClick = onRefresh) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = "Refresh",
                    tint = if (isDark) Color.White else Color.Black
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = if (isDark) Color.Black else Color.White
        )
    )
}
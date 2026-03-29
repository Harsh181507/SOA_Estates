package com.example.magnifiapplication

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Enable edge-to-edge (fullscreen layout)
        WindowCompat.setDecorFitsSystemWindows(window, false)

        // Make status bar transparent (PRO UI feel)
        window.statusBarColor = Color.TRANSPARENT

        setContent {
            MagnifiApp()
        }
    }
}
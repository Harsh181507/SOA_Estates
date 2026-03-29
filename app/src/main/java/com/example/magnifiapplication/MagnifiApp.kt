package com.example.magnifiapplication

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.magnifiapplication.ui.screens.WebViewScreen
import com.example.magnifiapplication.ui.screens.SplashScreen

@Composable
fun MagnifiApp() {

    MaterialTheme {

        val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = "splash" // 🔥 IMPORTANT FIX
        ) {

            composable("splash") {
                SplashScreen(
                    onNavigate = {
                        navController.navigate("web") {
                            popUpTo("splash") { inclusive = true }
                        }
                    }
                )
            }

            composable("web") {
                WebViewScreen()
            }
        }
    }
}
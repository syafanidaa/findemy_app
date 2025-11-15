package com.example.findemy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.findemy.core.navigation.MainNavigation
import com.example.findemy.ui.theme.FinDemyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FinDemyTheme {
                val navController = rememberNavController()
                MainNavigation(navController)
            }
        }
    }
}

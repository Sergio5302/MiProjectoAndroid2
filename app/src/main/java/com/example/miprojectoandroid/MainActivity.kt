package com.example.miprojectoandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.miprojectoandroid.presentation.navigation.NavGraph
import com.example.miprojectoandroid.ui.theme.MiProjectoAndroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MiProjectoAndroidTheme {
                NavGraph()
            }
        }
    }
}
package com.example.project

import MediaDetailScreen


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.project.ui.theme.ProjectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Enables edge-to-edge display to draw behind system bars (Status/Navigation)
        enableEdgeToEdge()

        setContent {
            // Replace 'YourProjectTheme' with your app's actual generated theme name
            ProjectTheme() {
                // Scaffold handles the window insets (safe padding for status and navigation bars)
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MediaDetailScreen(
                        modifier= Modifier
                            .fillMaxSize()
                            .padding(innerPadding) // Prevents content from clipping under the system bars
                    )
                }
            }
        }
    }
}
package com.example.tmdbfilm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.tmdbfilm.ui.navigation.AppNavigation
import com.example.tmdbfilm.ui.theme.TMDBFilmTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TMDBFilmTheme {
                // Memanggil Navigasi Utama Aplikasi
                AppNavigation()
            }
        }
    }
}

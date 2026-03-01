package com.example.chucknorrisjokesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.chucknorrisjokesapp.ui.screens.ChuckNorrisJokesApp
import com.example.chucknorrisjokesapp.ui.theme.ChuckNorrisJokesAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ChuckNorrisJokesAppTheme {
                ChuckNorrisJokesApp()
            }
        }
    }
}
package com.example.chucknorrisjokesapp.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.chucknorrisjokesapp.ui.appbars.BottomBar
import com.example.chucknorrisjokesapp.ui.appbars.TopBar
import com.example.chucknorrisjokesapp.viewmodel.ChuckNorrisJokesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChuckNorrisJokesApp() {
    val navController = rememberNavController()
    val viewModel: ChuckNorrisJokesViewModel = viewModel()

    Scaffold(
        topBar = { TopBar() },
        bottomBar = { BottomBar(navController) }
    ) { innerPadding ->
        val modifier: Modifier = Modifier.padding(innerPadding)
        NavHost(
            navController = navController,
            startDestination = "home"
        ) {
            composable(route = "home") {
                HomeScreen(modifier, viewModel)
            }
            composable(route = "settings") {
                SettingsScreen(modifier, viewModel)
            }
        }
    }
}
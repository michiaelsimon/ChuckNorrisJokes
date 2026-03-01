package com.example.chucknorrisjokesapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chucknorrisjokesapp.R
import com.example.chucknorrisjokesapp.ui.components.SmallHeading
import com.example.chucknorrisjokesapp.ui.dialog.ErrorDialog
import com.example.chucknorrisjokesapp.viewmodel.ChuckNorrisJokesViewModel

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: ChuckNorrisJokesViewModel
) {
    val uiState by viewModel.jokeUiState.collectAsState()

    Column(
        modifier = modifier.padding(horizontal = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        SmallHeading(stringResource(R.string.joke_page))
        Button(
            onClick = {viewModel.fetchJoke()},
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(R.string.get_a_joke),
                modifier = Modifier.padding(vertical = 12.dp),
                fontSize = 20.sp
            )
        }
        Spacer(Modifier.height(16.dp))
        if(uiState.isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center)
            {
                CircularProgressIndicator()
            }
        } else if(uiState.errorMessage != null) {
            ErrorDialog(
                message = stringResource(R.string.error_loading_joke),
                onDismiss = {viewModel.clearErrors()}
            )
        } else {
            Text(
                text = uiState.joke?.value ?: "",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(horizontal = 10.dp)
            )
        }
    }
}
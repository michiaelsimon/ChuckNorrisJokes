package com.example.chucknorrisjokesapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.chucknorrisjokesapp.R
import com.example.chucknorrisjokesapp.ui.components.DropdownList
import com.example.chucknorrisjokesapp.ui.components.SmallHeading
import com.example.chucknorrisjokesapp.ui.dialog.ErrorDialog
import com.example.chucknorrisjokesapp.viewmodel.ChuckNorrisJokesViewModel

@Composable
fun SettingsScreen(
    modifier: Modifier = Modifier,
    viewModel: ChuckNorrisJokesViewModel
) {
    val uiState by viewModel.categoriesUiState.collectAsState()

    Column(
        modifier = modifier.padding(horizontal = 8.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        SmallHeading(stringResource(R.string.settings))
        if (uiState.errorMessage != null) {
            ErrorDialog(
                message = stringResource(R.string.error_loading_categories),
                onDismiss = {viewModel.clearErrors()}
            )
        }
        DropdownList(
            title = stringResource(R.string.select_category),
            items = uiState.categories,
            onClick = {viewModel.selectedCategory = it},
            currentlySelected = viewModel.selectedCategory
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(top = 10.dp)
        ) {
            Checkbox(
                checked = viewModel.forceError.value,
                onCheckedChange = { viewModel.forceError.value = it }
            )
            Text(text = stringResource(R.string.force_api_error_for_demo))
        }

        HorizontalDivider(modifier = Modifier.padding(top = 20.dp))

        SmallHeading(stringResource(R.string.about))
        Text(stringResource(R.string.aboutText))
    }
}

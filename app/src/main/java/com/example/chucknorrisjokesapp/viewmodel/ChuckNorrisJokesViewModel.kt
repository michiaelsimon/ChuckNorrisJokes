package com.example.chucknorrisjokesapp.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.chucknorrisjokesapp.data.ChuckNorrisJokesRepository
import com.example.chucknorrisjokesapp.model.Joke
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class CategoriesUiState(
    val categories: List<String> = mutableStateListOf(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

data class JokeUiState(
    val joke: Joke? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class ChuckNorrisJokesViewModel: ViewModel() {
    private val repository = ChuckNorrisJokesRepository()
    private val _categoriesUiState = MutableStateFlow(CategoriesUiState())
    private val _jokeUiState = MutableStateFlow(JokeUiState())
    val categoriesUiState: StateFlow<CategoriesUiState> = _categoriesUiState.asStateFlow()
    val jokeUiState: StateFlow<JokeUiState> = _jokeUiState.asStateFlow()
    var selectedCategory: String = "random"
    var forceError = mutableStateOf(false)

    init {
        fetchCategories()
    }

    private fun fetchCategories() {
        viewModelScope.launch {
            _categoriesUiState.value = _categoriesUiState.value.copy(isLoading = true, errorMessage = null)
            try {
                var categories = repository.getCategories()
                categories = categories+"random"
                _categoriesUiState.value = _categoriesUiState.value.copy(categories = categories, isLoading = false)
            } catch (e: Exception) {
                _categoriesUiState.value = _categoriesUiState.value.copy(
                    isLoading = false,
                    errorMessage = "Error: ${e.message}"
                )
                e.printStackTrace()
            }
        }
    }

    fun fetchJoke() {
        viewModelScope.launch {
            _jokeUiState.value = _jokeUiState.value.copy(isLoading = true, errorMessage = null)
            try {
                val joke: Joke =
                if (forceError.value) {
                    throw IllegalArgumentException()
                } else {
                    repository.getJoke(selectedCategory)
                }
                _jokeUiState.value = _jokeUiState.value.copy(joke = joke, isLoading = false)
            } catch (e: Exception) {
                _jokeUiState.value = _jokeUiState.value.copy(
                    isLoading = false,
                    errorMessage = "Error: ${e.message}"
                )
                e.printStackTrace()
            }
        }
    }

    fun clearErrors() {
        _jokeUiState.value = _jokeUiState.value.copy(errorMessage = null)
        _categoriesUiState.value = _categoriesUiState.value.copy(errorMessage = null)
    }
}
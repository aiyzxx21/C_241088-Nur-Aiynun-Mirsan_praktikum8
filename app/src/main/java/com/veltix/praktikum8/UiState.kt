package com.veltix.praktikum8

sealed interface FilmUiState {

    data object Loading : FilmUiState

    data class Success(
        val films: List<Film>,
        val total: Int
    ) : FilmUiState

    data class Error(
        val message: String
    ) : FilmUiState
}

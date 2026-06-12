package com.ucaldas.apitaller.ui.viewmodel

// Sealed class: representa los 3 estados posibles de cualquier pantalla
sealed class UiState<out T> {
    object Loading : UiState<Nothing>()                         // Spinner
    data class Success<T>(val data: T) : UiState<T>()          // Datos listos
    data class Error(val message: String) : UiState<Nothing>()  // Error
}
package com.ucaldas.apitaller.ui.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ucaldas.apitaller.data.repository.DogRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DogViewModel : ViewModel() {

    private val repository = DogRepository()

    // Estado de la imagen actual del perro
    private val _dogImageUrl = MutableStateFlow<UiState<String>>(UiState.Loading)
    val dogImageUrl: StateFlow<UiState<String>> = _dogImageUrl

    // Estado de la lista de razas (para el selector)
    private val _breeds = MutableStateFlow<List<String>>(emptyList())
    val breeds: StateFlow<List<String>> = _breeds

    // Raza seleccionada actualmente
    private val _selectedBreed = MutableStateFlow<String?>(null)
    val selectedBreed: StateFlow<String?> = _selectedBreed

    init {
        loadBreeds()       // Carga la lista de razas al inicio
        fetchRandomDog()   // Muestra un perro random de entrada
    }

    // Carga todas las razas disponibles
    fun loadBreeds() {
        viewModelScope.launch {
            val result = repository.getAllBreeds()
            if (result.isSuccess) {
                // Las claves del Map son los nombres de razas
                _breeds.value = result.getOrNull()!!.message.keys.sorted()
            }
        }
    }

    // Obtiene un perro random (sin filtro de raza)
    fun fetchRandomDog() {
        viewModelScope.launch {
            _dogImageUrl.value = UiState.Loading
            val result = repository.getRandomDog()
            _dogImageUrl.value = if (result.isSuccess) {
                UiState.Success(result.getOrNull()!!.message)
            } else {
                UiState.Error(result.exceptionOrNull()?.message ?: "Error desconocido")
            }
        }
    }

    // Obtiene un perro de una raza específica
    fun fetchDogByBreed(breed: String) {
        _selectedBreed.value = breed
        viewModelScope.launch {
            _dogImageUrl.value = UiState.Loading
            val result = repository.getRandomDogByBreed(breed)
            _dogImageUrl.value = if (result.isSuccess) {
                UiState.Success(result.getOrNull()!!.message)
            } else {
                UiState.Error(result.exceptionOrNull()?.message ?: "Error desconocido")
            }
        }
    }
}
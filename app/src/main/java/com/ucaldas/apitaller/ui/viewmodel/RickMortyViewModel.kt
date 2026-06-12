package com.ucaldas.apitaller.ui.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ucaldas.apitaller.data.model.Character
import com.ucaldas.apitaller.data.repository.RickMortyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RickMortyViewModel : ViewModel() {

    private val repository = RickMortyRepository()

    private val _characters = MutableStateFlow<UiState<List<Character>>>(UiState.Loading)
    val characters: StateFlow<UiState<List<Character>>> = _characters

    init {
        fetchCharacters()
    }

    fun fetchCharacters() {
        viewModelScope.launch {
            _characters.value = UiState.Loading
            val result = repository.getCharacters()
            _characters.value = if (result.isSuccess) {
                UiState.Success(result.getOrNull()!!.results)
            } else {
                UiState.Error(result.exceptionOrNull()?.message ?: "Error desconocido")
            }
        }
    }
}
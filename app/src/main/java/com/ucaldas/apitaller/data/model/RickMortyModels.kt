package com.ucaldas.apitaller.data.model


// Respuesta principal de personajes
data class CharacterResponse(
    val results: List<Character>
)

// Cada personaje
data class Character(
    val id: Int,
    val name: String,
    val status: String,    // "Alive", "Dead", "unknown"
    val species: String,   // "Human", "Alien", etc.
    val image: String      // URL directa de la imagen ✅
)
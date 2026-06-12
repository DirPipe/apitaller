package com.ucaldas.apitaller.data.model

// Respuesta de imagen aleatoria
data class DogResponse(
    val message: String,   // URL de la imagen
    val status: String     // "success"
)

// Respuesta de todas las razas
data class DogBreedsResponse(
    val message: Map<String, List<String>>,  // { "husky": [], "labrador": [] }
    val status: String
)
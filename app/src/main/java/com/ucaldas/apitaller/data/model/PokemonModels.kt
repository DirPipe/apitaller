package com.ucaldas.apitaller.data.model

// Respuesta principal de la lista de pokémon
data class PokemonListResponse(
    val count: Int,
    val results: List<PokemonItem>
)

// Cada ítem de la lista (nombre + URL)
data class PokemonItem(
    val name: String,
    val url: String
) {
    // Extrae el ID del URL y construye la URL del artwork oficial
    fun getImageUrl(): String {
        val id = url.trimEnd('/').split("/").last()
        return "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/$id.png"
    }
}

// Detalle de un pokémon individual (para pantalla de detalle - Nivel 2)
data class PokemonDetail(
    val id: Int,
    val name: String,
    val sprites: PokemonSprites,
    val height: Int,
    val weight: Int
)

data class PokemonSprites(
    val front_default: String?   // Nullable porque puede no existir
)
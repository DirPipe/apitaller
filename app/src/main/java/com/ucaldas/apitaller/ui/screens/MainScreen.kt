package com.ucaldas.apitaller.ui.screens


import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.Column

@Composable
fun MainScreen() {
    var selectedTab by remember { mutableStateOf(0) }

    val tabs = listOf("🐾 Pokémon", "🛸 Rick & Morty", "🐶 Perritos")

    Column {
        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) }
                )
            }
        }

        // Muestra la pantalla correspondiente al tab seleccionado
        when (selectedTab) {
            0 -> PokemonScreen()
            1 -> RickMortyScreen()
            2 -> DogScreen()
        }
    }
}
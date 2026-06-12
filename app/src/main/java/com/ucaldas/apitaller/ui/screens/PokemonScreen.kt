package com.ucaldas.apitaller.ui.screens


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ucaldas.apitaller.ui.components.PokemonCard
import com.ucaldas.apitaller.ui.viewmodel.PokemonViewModel
import com.ucaldas.apitaller.ui.viewmodel.UiState

@Composable
fun PokemonScreen(
    viewModel: PokemonViewModel = viewModel()
) {
    // collectAsState() convierte el StateFlow en un State que Compose puede observar
    val uiState by viewModel.pokemonList.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {

        Text(
            text = "🐾 Pokémon",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(16.dp)
        )

        when (val state = uiState) {

            is UiState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is UiState.Success -> {
                // Muestra el total de pokémon (Ejercicio Nivel 1 ✅)
                Text(
                    text = "Total: ${state.data.count} pokémon",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                LazyColumn {
                    items(state.data.results) { pokemon ->
                        PokemonCard(pokemon = pokemon)
                    }
                }
            }

            is UiState.Error -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "😵 ${state.message}",
                            color = Color.Red
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = { viewModel.fetchPokemonList() }) {
                            Text("Reintentar")
                        }
                    }
                }
            }
        }
    }
}
package com.ucaldas.apitaller.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ucaldas.apitaller.ui.components.DogCard
import com.ucaldas.apitaller.ui.viewmodel.DogViewModel
import com.ucaldas.apitaller.ui.viewmodel.UiState

@Composable
fun DogScreen(
    viewModel: DogViewModel = viewModel()
) {
    val dogImageState by viewModel.dogImageUrl.collectAsState()
    val breeds by viewModel.breeds.collectAsState()
    val selectedBreed by viewModel.selectedBreed.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {

        Text(
            text = "🐶 Perritos",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(16.dp)
        )

        // Botón de imagen random
        Button(
            onClick = { viewModel.fetchRandomDog() },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Text("🎲 Perrito aleatorio")
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Selector de razas (scroll horizontal)
        if (breeds.isNotEmpty()) {
            Text(
                text = "Filtrar por raza:",
                style = MaterialTheme.typography.labelMedium,
                modifier = Modifier.padding(start = 16.dp)
            )
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(breeds) { breed ->
                    FilterChip(
                        selected = selectedBreed == breed,
                        onClick = { viewModel.fetchDogByBreed(breed) },
                        label = { Text(breed.replaceFirstChar { it.uppercase() }) }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Imagen del perro
        when (val state = dogImageState) {

            is UiState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is UiState.Success -> {
                DogCard(imageUrl = state.data)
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
                        Button(onClick = { viewModel.fetchRandomDog() }) {
                            Text("Reintentar")
                        }
                    }
                }
            }
        }
    }
}
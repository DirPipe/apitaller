package com.ucaldas.apitaller

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.ucaldas.apitaller.ui.screens.MainScreen
import com.ucaldas.apitaller.ui.theme.ApitallerTheme  // ← El nombre del tema varía según tu proyecto

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Reemplaza ApiMovilTheme por el nombre de tema que Android Studio generó
            // (busca el archivo ui/theme/Theme.kt para ver el nombre exacto)
            ApitallerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreen()   // ← Este es el único cambio necesario aquí
                }
            }
        }
    }
}
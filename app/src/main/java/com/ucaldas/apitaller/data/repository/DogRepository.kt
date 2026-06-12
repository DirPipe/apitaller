package com.ucaldas.apitaller.data.repository

import com.ucaldas.apitaller.data.model.DogBreedsResponse
import com.ucaldas.apitaller.data.model.DogResponse
import com.ucaldas.apitaller.data.remote.RetrofitInstance

class DogRepository {

    private val api = RetrofitInstance.dogApi

    // Obtiene una imagen aleatoria de cualquier raza
    suspend fun getRandomDog(): Result<DogResponse> {
        return try {
            Result.success(api.getRandomDog())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Obtiene una imagen de una raza específica
    suspend fun getRandomDogByBreed(breed: String): Result<DogResponse> {
        return try {
            Result.success(api.getRandomDogByBreed(breed))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Obtiene el listado de todas las razas disponibles
    suspend fun getAllBreeds(): Result<DogBreedsResponse> {
        return try {
            Result.success(api.getAllBreeds())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
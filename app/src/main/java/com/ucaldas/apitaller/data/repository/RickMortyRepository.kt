package com.ucaldas.apitaller.data.repository

import com.ucaldas.apitaller.data.model.CharacterResponse
import com.ucaldas.apitaller.data.remote.RetrofitInstance

class RickMortyRepository {

    private val api = RetrofitInstance.rickMortyApi

    suspend fun getCharacters(): Result<CharacterResponse> {
        return try {
            Result.success(api.getCharacters())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
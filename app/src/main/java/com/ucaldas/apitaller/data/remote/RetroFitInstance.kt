package com.ucaldas.apitaller.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// object = Singleton en Kotlin. Solo existe una instancia de cada API.
object RetrofitInstance {

    // PokéAPI
    val pokemonApi: PokemonApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://pokeapi.co/api/v2/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PokemonApiService::class.java)
    }

    // Rick & Morty API
    val rickMortyApi: RickMortyApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://rickandmortyapi.com/api/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(RickMortyApiService::class.java)
    }

    // Dog API
    val dogApi: DogApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://dog.ceo/api/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(DogApiService::class.java)
    }
}
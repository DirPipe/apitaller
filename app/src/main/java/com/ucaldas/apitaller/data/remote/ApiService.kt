package com.ucaldas.apitaller.data.remote

import com.ucaldas.apitaller.data.model.CharacterResponse
import com.ucaldas.apitaller.data.model.DogBreedsResponse
import com.ucaldas.apitaller.data.model.DogResponse
import com.ucaldas.apitaller.data.model.PokemonDetail
import com.ucaldas.apitaller.data.model.PokemonListResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

// ─────────────────────────────────────────
// PokéAPI — https://pokeapi.co/api/v2/
// ─────────────────────────────────────────
interface PokemonApiService {

    // GET https://pokeapi.co/api/v2/pokemon?limit=20&offset=0
    @GET("pokemon")
    suspend fun getPokemonList(
        @Query("limit") limit: Int = 20,
        @Query("offset") offset: Int = 0
    ): PokemonListResponse

    // GET https://pokeapi.co/api/v2/pokemon/pikachu
    @GET("pokemon/{name}")
    suspend fun getPokemonDetail(
        @Path("name") name: String
    ): PokemonDetail
}

// ─────────────────────────────────────────
// Rick & Morty API — https://rickandmortyapi.com/api/
// ─────────────────────────────────────────
interface RickMortyApiService {

    // GET https://rickandmortyapi.com/api/character?page=1
    @GET("character")
    suspend fun getCharacters(
        @Query("page") page: Int = 1
    ): CharacterResponse
}

// ─────────────────────────────────────────
// Dog CEO API — https://dog.ceo/api/
// ─────────────────────────────────────────
interface DogApiService {

    // GET https://dog.ceo/api/breeds/image/random
    @GET("breeds/image/random")
    suspend fun getRandomDog(): DogResponse

    // GET https://dog.ceo/api/breed/husky/images/random
    @GET("breed/{breed}/images/random")
    suspend fun getRandomDogByBreed(
        @Path("breed") breed: String
    ): DogResponse

    // GET https://dog.ceo/api/breeds/list/all
    @GET("breeds/list/all")
    suspend fun getAllBreeds(): DogBreedsResponse
}
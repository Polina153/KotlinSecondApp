package com.example.kotlinsecondapp.rickandmorty

import retrofit2.Call
import retrofit2.http.GET

interface RickAndMortyApi {
    @GET("character")
    fun getCharacters(): Call<CharactersResponse>
}

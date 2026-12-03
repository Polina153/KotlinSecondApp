package com.example.kotlinsecondapp.rickandmorty

data class Character(
    val id: Int,
    val name: String,
    val image: String,
    val species: String
)

data class CharactersResponse(
    val info: Info,
    val results: List<Character>
)

data class Info(
    val count: Int,
    val pages: Int,
    val next: String?,
    val prev: String?
)

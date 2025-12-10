package com.tuusuario.starwarsapi.data.model

data class SpeciesResponse(
    val results: List<Specie>
)

data class Specie(
    val average_height: String,
    val average_lifespan: String,
    val classification: String,
    val created: String,
    val designation: String,
    val edited: String,
    val eye_colors: String,
    val hair_colors: String,
    val homeworld: String,
    val language: String,
    val name: String,

    )

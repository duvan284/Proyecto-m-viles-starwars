package com.tuusuario.starwarsapi.data.model

import android.R


data class PlanetsResponse(
    val results: List<Planet>
)
data class Planet(
    val name: String,
    val rotation_period: String,
    val orbital_period: String,
    val diameter: String,
    val climate: String,
    val gravity: String,
    val terrain: String,
    val surface_water: String,
    val population: String
)
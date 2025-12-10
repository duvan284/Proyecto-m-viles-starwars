package com.tuusuario.starwarsapi.data.model

data class FilmResponse(val results: List<Film>)
data class Film(
    val title: String,
    val director: String,
    val producer: String,
    val release_date: String,

    // Mas detalles utiliazando endopoids por id
    val episode_id: String,
    val opening_crawl: String,
    val characters: List<String>,
    val planets: List<String>,
    val starships: List<String>,
    val vehicles: List<String>,
    val species: List<String>,
    val created: String,
    val edited: String,
    val url: String
    )

package com.tuusuario.starwarsapi.data.model

data class PeopleResponse(
    val results: List<Person>
)
data class Person(
    val name: String,
    val height: String,
    val mass: String,
    val hair_color: String,
    val skin_color: String,
    val eye_color: String,
    val birth_year: String,
    val gender: String,

    // Mas Detalles Utilizando el endpoin con Id
    val homeworld: String,        // planeta origen
    val films: List<String>,
    val species: List<String>,
    val vehicles: List<String>,
    val starships: List<String>,
    val created: String,
    val edited: String,
    val url: String
)
//data class FilmsPeople(val name: String)
//data class SpeciesPeople(val name: String)
//data class PlanetsPeople(val name: String)
//data class VehiclesPeople(val name: String)
//data class StarshipsPeople(val name: String)
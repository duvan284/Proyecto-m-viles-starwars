package com.tuusuario.starwarsapi.data.Repository

import com.tuusuario.starwarsapi.data.Network.StarWarsApi
import com.tuusuario.starwarsapi.data.Network.StarWarsApi.retrofitService
import com.tuusuario.starwarsapi.data.Network.StarWarsApiService
import retrofit2.Retrofit

class StarWarsRepository {

    suspend fun getPeople() = retrofitService.getPeople()
    suspend fun getPersonById(id: Int) = retrofitService.getPersonById(id)
    suspend fun getFilms() = retrofitService.getFilms()
    suspend fun getFilmsById(id: Int) = retrofitService.getfilmsById(id)
    suspend fun getPlanets() = retrofitService.getPlanets()
    suspend fun getStarships() = retrofitService.getStarships()
    suspend fun  getVehicles() = retrofitService.getVehicles()
    suspend fun getSpecies() = retrofitService.getSpecies()
}

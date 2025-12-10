package com.tuusuario.starwarsapi.data.Network

import com.tuusuario.starwarsapi.data.model.Film
import com.tuusuario.starwarsapi.data.model.FilmResponse
import com.tuusuario.starwarsapi.data.model.PeopleResponse
import com.tuusuario.starwarsapi.data.model.Person
import com.tuusuario.starwarsapi.data.model.PlanetsResponse
import com.tuusuario.starwarsapi.data.model.SpeciesResponse
import com.tuusuario.starwarsapi.data.model.StarshipsResponse
import com.tuusuario.starwarsapi.data.model.VehiclesResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Url

private const val BASE_URL = "https://swapi.dev/api/"

val retrofit = Retrofit.Builder()
    .baseUrl(BASE_URL)
    .addConverterFactory(GsonConverterFactory.create())
    .build()

interface StarWarsApiService {

    @GET("people/")
    suspend fun getPeople(): PeopleResponse

    @GET("people/{id}/")
    suspend fun getPersonById(@Path("id") id: Int): Person


    @GET("films/")
    suspend fun getFilms(): FilmResponse
    @GET("films/{id}/")
    suspend fun getfilmsById(@Path("id") id: Int): Film

    @GET("planets/")
    suspend fun getPlanets(): PlanetsResponse
    @GET("starships/")
    suspend fun getStarships(): StarshipsResponse

    @GET("vehicles/")
    suspend fun  getVehicles(): VehiclesResponse

    @GET("species/")
    suspend fun  getSpecies(): SpeciesResponse


}

object StarWarsApi {
    val retrofitService: StarWarsApiService by lazy {
        retrofit.create(StarWarsApiService::class.java)
    }
}

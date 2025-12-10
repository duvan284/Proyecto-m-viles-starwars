package com.tuusuario.starwarsapi.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tuusuario.starwarsapi.data.model.Person
import kotlinx.coroutines.launch
import androidx.compose.runtime.State
import com.tuusuario.starwarsapi.data.Repository.StarWarsRepository
import com.tuusuario.starwarsapi.data.model.Film
import com.tuusuario.starwarsapi.data.model.Planet
import com.tuusuario.starwarsapi.data.model.Specie
import com.tuusuario.starwarsapi.data.model.Starship
import com.tuusuario.starwarsapi.data.model.Vehicle


class StarWars_ViewModel: ViewModel(){

    private val repository = StarWarsRepository()

    private val _people = mutableStateOf<List<Person>>(emptyList())
    val people: State<List<Person>> = _people
    private val _person = mutableStateOf<Person?>(null)
    val person: State<Person?> = _person
    private val _films = mutableStateOf<List<Film>>(emptyList())
    val films: State<List<Film>> = _films
    private val _filmId = mutableStateOf<Film?>(null)
    val filmId: State<Film?> = _filmId
    private val _planets = mutableStateOf<List<Planet>>(emptyList())
    val planets: State<List<Planet>> = _planets

    private val _starships = mutableStateOf<List<Starship>>(emptyList())
    val Starships: State<List<Starship>> = _starships

    private val _vehicles = mutableStateOf<List<Vehicle>>(emptyList())
    val Vehicles: State<List<Vehicle>> = _vehicles
    private val _species = mutableStateOf<List<Specie>>(emptyList())
    val Species: State<List<Specie>> = _species

    fun getPeopleData() {
        viewModelScope.launch {
            try {
                val response = repository.getPeople()
                _people.value = response.results
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

    }
    fun loadDetailPeople(id: Int){
        viewModelScope.launch {
            try {
                _person.value = repository.getPersonById(id)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    fun getFilmsData(){
        viewModelScope.launch {
            try {
                val response = repository.getFilms()
                _films.value = response.results
            }catch (e: Exception){
                e.printStackTrace()
            }
        }
    }
    fun LoadDetailFilm(id: Int){
        viewModelScope.launch {
            try {
                _filmId.value = repository.getFilmsById(id)
            }catch (e: Exception){
                e.printStackTrace()
            }
        }
    }
    fun getPlanetsData(){
        viewModelScope.launch {
            try {
                val response = repository.getPlanets()
                _planets.value = response.results
            }catch (e: Exception){
                e.printStackTrace()
            }
        }
    }
    fun getStarshipsData(){
        viewModelScope.launch {
            try {
                val response = repository.getStarships()
                _starships.value = response.results
            }catch (e: Exception){
                e.printStackTrace()
            }
        }
    }
    fun getVehiclesData(){
        viewModelScope.launch(){
            try{
                val response = repository.getVehicles()
                _vehicles.value = response.results
            }catch (e: Exception){
                e.printStackTrace()
            }
        }
    }
    fun getSpeciesData(){
        viewModelScope.launch {
            try {
                val resposne = repository.getSpecies()
                _species.value = resposne.results
            }catch (e: Exception){
                e.printStackTrace()
            }
        }

    }

}
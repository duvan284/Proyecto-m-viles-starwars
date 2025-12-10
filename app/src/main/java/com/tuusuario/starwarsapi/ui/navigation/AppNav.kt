package com.tuusuario.starwarsapi.ui.navigation

import androidx.compose.foundation.gestures.ScrollableState
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.tuusuario.starwarsapi.ui.Screens.FilmScreen
import com.tuusuario.starwarsapi.ui.Screens.FilmsDetailsScreen
import com.tuusuario.starwarsapi.ui.Screens.PeopleScreen
import com.tuusuario.starwarsapi.ui.Screens.PersonDetailScreen
import com.tuusuario.starwarsapi.ui.Screens.PlanetScreen
import com.tuusuario.starwarsapi.ui.Screens.SpeciesScreen
import com.tuusuario.starwarsapi.ui.Screens.StarWarsScreen
import com.tuusuario.starwarsapi.ui.Screens.StarshipsScreen
import com.tuusuario.starwarsapi.ui.Screens.VehiculesScreen

sealed class Screens(val route: String) {
    object Home : Screens("home")
    object People : Screens("people")
    object PersonDetails : Screens("person_detail/{id}") {
        fun sendId(id:Int) = "person_detail/$id"
    }
    object Films : Screens("films")
    object FilmDetails : Screens("film_detail/{id}") {
        fun sendId(id:Int) = "film_detail/$id"
    }
    object Planets: Screens("planets")
    object Starships: Screens("starships")
    object Vehicles: Screens("vehicles")
    object Species: Screens ("species")
}

@Composable
fun AppNavHost() {
    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = Screens.Home.route) {

        composable(Screens.Home.route) {
            StarWarsScreen(
                onGoPeople = { nav.navigate(Screens.People.route) },
                onGoFilms = { nav.navigate(Screens.Films.route) },
                onGoPlanets = {nav.navigate(Screens.Planets.route)},
                onGoStarships = {nav.navigate(Screens.Starships.route)},
                onGoVehicles = {nav.navigate(Screens.Vehicles.route)},
                onGoSpecies = {nav.navigate(Screens.Species.route)}
            )
        }

        //composable(Screens.People.route) { PeopleScreen()
        //}
        //composable(Screens.Films.route) { FilmScreen()
        //}
        composable(Screens.Planets.route) { PlanetScreen()
        }
        composable(Screens.Starships.route) { StarshipsScreen()
        }
        composable(Screens.Vehicles.route) { VehiculesScreen()
        }
        composable(Screens.Species.route){ SpeciesScreen()
        }


        //  PANTALLA LISTA DE PERSONAJES
        composable(Screens.People.route) {
            PeopleScreen(
                onGoPersonDetails = { id ->
                    nav.navigate(Screens.PersonDetails.sendId(id))
                }
            )
        }
        composable(
            route = Screens.PersonDetails.route,
            arguments = listOf(navArgument("id"){ type = NavType.IntType })
        ) { backStack ->

            val id = backStack.arguments?.getInt("id") ?: 1
            PersonDetailScreen(id = id)
        }

        //  PANTALLA LISTA DE PELICULAS
        composable(Screens.Films.route) {
            FilmScreen(
                onGoFilmsDetails = { id ->
                    nav.navigate(Screens.FilmDetails.sendId(id))
                }
            )
        }
        composable(
            route = Screens.FilmDetails.route,
            arguments = listOf(navArgument("id"){ type = NavType.IntType })
        ) { backStack ->

            val id = backStack.arguments?.getInt("id") ?: 1
            FilmsDetailsScreen(id = id)
        }

    }
}

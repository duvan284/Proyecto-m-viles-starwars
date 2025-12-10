package com.tuusuario.starwarsapi.ui.Screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tuusuario.starwarsapi.R
import com.tuusuario.starwarsapi.viewmodel.StarWars_ViewModel

@Composable
fun FilmsDetailsScreen(id:Int,starWars_ViewModel: StarWars_ViewModel = viewModel()) {

val FilmId = starWars_ViewModel.filmId.value

    LaunchedEffect(id){
        starWars_ViewModel.LoadDetailFilm(id)
    }
    Box() {
        Image(
            painter = painterResource(id = R.drawable.fondo1), // Tu imagen
            contentDescription = "Fondo_pantalla",
            modifier = Modifier
                .fillMaxSize(),
            contentScale = ContentScale.Crop // Ajusta cómo se muestra
        )

        FilmId?.let {
            Column(Modifier.padding(20.dp)) {
                Text("🎞️ Titulo_Pelicula: ${it.title}", fontSize = 22.sp,
                    color = (Color.White),
                    textAlign = TextAlign.Center)
                Spacer(Modifier.height(14.dp))

                Text("Director: ${it.director}",
                    color = (Color.White))
                Text("Productor: ${it.producer}",
                    color = (Color.White))
                Text("Ano de Lanzamiento: ${it.release_date}",
                    color = (Color.White))

                Spacer(Modifier.height(14.dp))
                Text("🎬 Episodio: ${it.episode_id}",
                    color = (Color.White))
                Spacer(Modifier.height(14.dp))

                Text(" Rastreo de Apertura: ${it.opening_crawl}",
                    color = (Color.White))
                Spacer(Modifier.height(14.dp))

                Text("Caracteristicas: ${it.characters.size}",
                    color = (Color.White))
                Text("🌍  planetas: ${it.planets.size}",
                    color = (Color.White))
                Text("🛰 Naves Espaciales: ${it.starships.size}",
                    color = (Color.White))
                Text("🚘 Vehículos: ${it.vehicles.size}",
                    color = (Color.White))
                Text("👽 Especies: ${it.species.size}",
                    color = (Color.White))
                Text("🗞️ Creacion: ${it.created}",
                    color = (Color.White))
                Text("📰 Edicion: ${it.edited}",
                    color = (Color.White))
                Text(" URL: ${it.url}",
                    color = (Color.White))

            }
        }
    }
}
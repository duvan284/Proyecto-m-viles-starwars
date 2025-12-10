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
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tuusuario.starwarsapi.R
import com.tuusuario.starwarsapi.viewmodel.StarWars_ViewModel

@Composable
fun PersonDetailScreen(id:Int,starWars_Viewmodel: StarWars_ViewModel = viewModel()) {
    val person = starWars_Viewmodel.person.value

    LaunchedEffect(id) {
        starWars_Viewmodel.loadDetailPeople(id)
    }
    Box() {
        Image(
            painter = painterResource(id = R.drawable.fondo1), // Tu imagen
            contentDescription = "Fondo_pantalla",
            modifier = Modifier
                .fillMaxSize(),
            contentScale = ContentScale.Crop // Ajusta cómo se muestra
        )
        person?.let {
            Column(Modifier.padding(20.dp)) {
                Text("Nombre: ${it.name}",
                    fontSize = 30.sp,
                    color = (Color.White),
                    textAlign = TextAlign.Center
                    )
                Spacer(Modifier.height(20.dp))

                Text("Altura: ${it.height}",
                    fontSize = 20.sp,
                    color = (Color.White))
                Text("Peso: ${it.mass}",
                    fontSize = 20.sp,
                    color = (Color.White))
                Text("Color de cabello: ${it.hair_color}",
                    fontSize = 20.sp,
                    color = (Color.White))
                Text(text = "Color_piel: ${it.skin_color}",
                    fontSize = 20.sp,
                    color = (Color.White))
                Text(text = "👁️ color Ojos: ${it.eye_color}",
                    fontSize = 20.sp,
                    color = (Color.White))
                Text(text = "Ano_nacimeinto: ${it.birth_year}",
                    fontSize = 20.sp,
                    color = (Color.White))
                Text("Género: ${it.gender}",
                    fontSize = 20.sp,
                    color = (Color.White))

                Spacer(Modifier.height(20.dp))

                Text("🌍 Mundo: ${it.homeworld}",
                    fontSize = 20.sp,
                    color = (Color.White))
                Text("🎬 Películas: ${it.films.size}",
                    fontSize = 20.sp,
                    color = (Color.White))
                Text("👾 Especies: ${it.species.size}",
                    fontSize = 20.sp,
                    color = (Color.White))
                Text("🚘 Vehículos: ${it.vehicles.size}",
                    fontSize = 20.sp,
                    color = (Color.White))
                Text("🛰 Naves Espaciales: ${it.starships.size}",
                    fontSize = 20.sp,
                    color = (Color.White))
                Text("🗞️ Creacion: ${it.created}",
                    fontSize = 20.sp,
                    color = (Color.White))
                Text("📰 Edicion: ${it.edited}",
                    fontSize = 20.sp,
                    color = (Color.White))
                Text(" URL: ${it.url}",
                    fontSize = 20.sp,
                    color = (Color.White))

                Spacer(Modifier.height(20.dp))

                Image(
                    painter = painterResource(id = R.drawable.starwars), // Tu imagen
                    contentDescription = "img_detail_people",
                    modifier = Modifier
                        .fillMaxSize(),
                    contentScale = ContentScale.Crop // Ajusta cómo se muestra
                )
            }
        } ?: Text("Cargando personaje...", Modifier.padding(20.dp))
    }
}

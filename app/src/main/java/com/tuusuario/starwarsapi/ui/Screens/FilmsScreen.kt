package com.tuusuario.starwarsapi.ui.Screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tuusuario.starwarsapi.R
import com.tuusuario.starwarsapi.viewmodel.StarWars_ViewModel

@Composable
fun FilmScreen(starWars_ViewModel: StarWars_ViewModel = viewModel(),
               onGoFilmsDetails: (id: Int) -> Unit) {
    val films = starWars_ViewModel.films.value
    var searchText by remember { mutableStateOf("") }

    // Filtrado de personajes (nombre contiene lo escrito)
    val filteredfilm = films.filter {
        it.title.contains(searchText, ignoreCase = true)
    }
    Box( ) {
        Image(
            painter = painterResource(id = R.drawable.fondo), // Tu imagen
            contentDescription = "Fondo_pantalla",
            //contentDescription = null,
            modifier = Modifier
                .fillMaxSize(),
            contentScale = ContentScale.Crop // Ajusta cómo se muestra
        )
        Column() {
            Button(
                onClick = { starWars_ViewModel.getFilmsData() },
                modifier = Modifier.fillMaxWidth().padding(8.dp)
            ) {
                Text("Cargar Peliculas")
            }
            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                label = { Text("Buscar Pelicula...", color = Color.White) },
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Transparent),
                textStyle = TextStyle(color = Color.White)
            )
            Spacer(Modifier.height(10.dp))

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(filteredfilm) { character ->
                    Column(
                        modifier = Modifier
                            .padding(15.dp)
                    ) {
                        Text(
                            text = "🎥 Titulo Pelicula: ${character.title}",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = (Color.White)
                        )
                        Text(text = "Director: ${character.director}",
                            color = (Color.White))
                        Text(text = "Productor: ${character.producer}",
                            color = (Color.White))
                        Text(text = "fecha_Lanzamiento: ${character.release_date}",
                            color = (Color.White))
                        Text(
                            text = "Ver mas Detalles ",
                            color = (Color.Blue),
                            modifier = Modifier
                                .clickable {
                                    val id = films.indexOf(character) + 1  // API usa 1..82
                                    onGoFilmsDetails(id)        // ← Llamada al detalle
                                }
                                .padding(10.dp)
                        )

                        Divider(modifier = Modifier.padding(vertical = 10.dp))
                    }
                }
            }
        }
    }
}
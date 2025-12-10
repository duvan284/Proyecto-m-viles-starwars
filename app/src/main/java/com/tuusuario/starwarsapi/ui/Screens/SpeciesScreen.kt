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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tuusuario.starwarsapi.R
import com.tuusuario.starwarsapi.viewmodel.StarWars_ViewModel

@Composable
fun SpeciesScreen(starWars_ViewModel: StarWars_ViewModel = viewModel()) {
    val species = starWars_ViewModel.Species.value
    var searchText by remember { mutableStateOf("") }

    // Filtrado de personajes (nombre contiene lo escrito)
    val filteredspecie = species.filter {
        it.name.contains(searchText, ignoreCase = true)
    }
    Box( ) {
        Image(
            painter = painterResource(id = R.drawable.fondo2), // Tu imagen
            contentDescription = "Fondo_pantalla",
            //contentDescription = null,
            modifier = Modifier
                .fillMaxSize(),
            contentScale = ContentScale.Crop // Ajusta cómo se muestra
        )
        Column() {
            Button(
                onClick = { starWars_ViewModel.getSpeciesData() },
                modifier = Modifier.fillMaxWidth().padding(8.dp)
            ) {
                Text("Cargar personajes")
            }
            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                label = { Text("Buscar Specie...", color = Color.White) },
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Transparent),
                textStyle = TextStyle(color = Color.White)
            )
            Spacer(Modifier.height(10.dp))
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(filteredspecie) { character ->
                    Column(
                        modifier = Modifier
                            .padding(15.dp)
                    ) {
                        Text(
                            text = "👽 Nombre: ${character.name}",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            color = Color.White
                        )
                        Spacer(Modifier.height(14.dp))

                        Text(text = "Altura: ${character.average_height}",
                            color = Color.White
                        )
                        Text(text = "Peso: ${character.average_lifespan}",
                            color = Color.White
                        )
                        Text(text = "Clasificacion: ${character.classification}",
                            color = Color.White
                        )
                        Text(text = "Creacion: ${character.created}",
                            color = Color.White
                        )
                        Text(text = "Destino: ${character.designation}",
                            color = Color.White
                        )
                        Text(text = "Edicion: ${character.edited}",
                            color = Color.White
                        )
                        Text(text = "👀Color Ojos: ${character.eye_colors}",
                            color = Color.White
                        )
                        Text(text = "Color Pelo: ${character.hair_colors}",
                            color = Color.White
                        )
                        Text(text = "🪐 Planeta Origen: ${character.homeworld}",
                            color = Color.White
                        )
                        Text(text = "Lenguaje: ${character.language}",
                            color = Color.White
                        )

                        Divider(modifier = Modifier.padding(vertical = 10.dp))
                    }
                }
            }
        }
    }
}
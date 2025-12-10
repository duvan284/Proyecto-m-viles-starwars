package com.tuusuario.starwarsapi.ui.Screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tuusuario.starwarsapi.R
import com.tuusuario.starwarsapi.viewmodel.StarWars_ViewModel

@Composable
fun StarWarsScreen(onGoPeople: () -> Unit, onGoFilms: () -> Unit,
                   onGoPlanets: () -> Unit, onGoStarships: () -> Unit,
                   onGoVehicles: () -> Unit, onGoSpecies: () -> Unit){
    val Scrolatte = rememberScrollState()
    Box(){
        Image(
            painter = painterResource(id = R.drawable.fondo1), // Tu imagen
            contentDescription = "Fondo_pantalla",
            modifier = Modifier
                .fillMaxSize(),
            contentScale = ContentScale.Crop // Ajusta cómo se muestra
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(Scrolatte)
                //.background(Color.DarkGray)
        ) {

            Spacer(modifier = Modifier.height(10.dp))
            Image(
                painter = painterResource(R.drawable.inicio),
                contentDescription = "Star Wars",
                modifier = Modifier
                    .size(width = 500.dp, height = 250.dp) // Tamaño fijo
                    .fillMaxWidth()

            )
            Spacer(modifier = Modifier.height(30.dp))

            Text(
                text = "Saga Skywalker",
                modifier = Modifier
                    .align(Alignment.CenterHorizontally),
                style = TextStyle(
                    fontSize = 45.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif,
                    color = Color.White
                )
            )
            Spacer(modifier = Modifier.height(45.dp))

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .weight(1f)          // Ocupa el 50% del ancho
                        .padding(8.dp)
                ) {
                    Text(
                        text = "Personajes StarWars",
                        style = TextStyle(
                            fontWeight = FontWeight.Bold,
                            color = Color.White

                        )
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Image(
                        painter = painterResource(R.drawable.people),
                        contentDescription = "Star Wars",
                        modifier = Modifier
                            .fillMaxWidth()
                            .size(width = 120.dp, height = 120.dp) // Tamaño fijo
                            .clip(CircleShape)
                    )
                    Spacer(modifier = Modifier.height(15.dp))

                    Button(
                        onClick = onGoPeople
                    ) {
                        Text(
                            text = "Ingresar"
                        )
                    }
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,

                    modifier = Modifier
                        .weight(1f)          // Ocupa el 50% del ancho
                        .padding(8.dp)
                ) {
                    Text(
                        text = "Lista Peliculas",
                        style = TextStyle(
                            fontWeight = FontWeight.Bold,
                            color = Color.White

                        )

                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Image(
                        painter = painterResource(R.drawable.films),
                        contentDescription = "Star Wars",
                        modifier = Modifier
                            .fillMaxWidth()
                            .size(width = 110.dp, height = 110.dp) // Tamaño fijo
                            .clip(RoundedCornerShape(16.dp))
                    )
                    Spacer(modifier = Modifier.height(15.dp))

                    Button(
                        onClick = onGoFilms
                    ) {
                        Text(
                            text = "Ingresar"
                        )
                    }

                }
            }
            Spacer(modifier = Modifier.height(25.dp))
            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .weight(1f)          // Ocupa el 50% del ancho
                        .padding(8.dp)
                ) {
                    Text(
                        text = "Lista de Planetas",
                        style = TextStyle(
                            fontWeight = FontWeight.Bold,
                            color = Color.White

                        )

                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Image(
                        painter = painterResource(R.drawable.planetas),
                        contentDescription = "Star Wars",
                        modifier = Modifier
                            .fillMaxWidth()
                            .size(width = 120.dp, height = 120.dp) // Tamaño fijo
                            .clip(CircleShape)
                    )
                    Spacer(modifier = Modifier.height(15.dp))

                    Button(
                        onClick = onGoPlanets
                    ) {
                        Text(
                            text = "Ingresar"
                        )
                    }
                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,

                    modifier = Modifier
                        .weight(1f)          // Ocupa el 50% del ancho
                        .padding(8.dp)
                ) {
                    Text(
                        text = "Lista de Naves Especiales",
                        style = TextStyle(
                            fontWeight = FontWeight.Bold,
                            color = Color.White

                        )
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Image(
                        painter = painterResource(R.drawable.naves),
                        contentDescription = "Star Wars",
                        modifier = Modifier
                            .fillMaxWidth()
                            .size(width = 120.dp, height = 120.dp) // Tamaño fijo
                            .clip(CircleShape)
                    )
                    Spacer(modifier = Modifier.height(15.dp))

                    Button(
                        onClick = onGoStarships
                    ) {
                        Text(
                            text = "Ingresar"
                        )
                    }

                }
            }
            Spacer(modifier = Modifier.height(25.dp))
            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .weight(1f)          // Ocupa el 50% del ancho
                        .padding(8.dp)
                ) {
                    Text(
                        text = "Lista de Vehiculos",
                        style = TextStyle(
                            fontWeight = FontWeight.Bold,
                            color = Color.White

                        )

                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Image(
                        painter = painterResource(R.drawable.vehicles),
                        contentDescription = "Star Wars",
                        modifier = Modifier
                            .fillMaxWidth()
                            .size(width = 120.dp, height = 120.dp) // Tamaño fijo
                            .clip(CircleShape)
                    )
                    Spacer(modifier = Modifier.height(15.dp))

                    Button(
                        onClick = onGoVehicles
                    ) {
                        Text(
                            text = "Ingresar"
                        )
                    }
                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,

                    modifier = Modifier
                        .weight(1f)          // Ocupa el 50% del ancho
                        .padding(8.dp)
                ) {
                    Text(
                        text = "Lista de Especies",
                        style = TextStyle(
                            fontWeight = FontWeight.Bold,
                            color = Color.White

                        )
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Image(
                        painter = painterResource(R.drawable.species),
                        contentDescription = "Star Wars",
                        modifier = Modifier
                            .fillMaxWidth()
                            .size(width = 130.dp, height = 130.dp) // Tamaño fijo
                            .clip(RoundedCornerShape(20.dp))
                    )
                    Spacer(modifier = Modifier.height(15.dp))

                    Button(
                        onClick = onGoSpecies
                    ) {
                        Text(
                            text = "Ingresar"
                        )
                    }

                }
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    //.weight(1f)          // Ocupa el 50% del ancho
                    .padding(8.dp)
            ) {

                Spacer(modifier = Modifier.height(10.dp))

                Image(
                    painter = painterResource(R.drawable.footer),
                    contentDescription = "Star Wars",
                    modifier = Modifier
                        .fillMaxWidth()
                        .size(width = 500.dp, height = 250.dp), // Tamaño fijo

                )
                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "Todos los derechos Reservados StarWars",
                    style = TextStyle(
                        color = Color.White
                    ))
            }
            /*Column(
            horizontalAlignment = Alignment.CenterHorizontally,

            modifier = Modifier
                .weight(1f)          // Ocupa el 50% del ancho
                .padding(8.dp)
        ) {
            Text(
                text = "Endpoint1"
            )
            Spacer(modifier = Modifier.height(10.dp))

            Image(
                painter = painterResource(R.drawable.starwars),
                contentDescription = "Star Wars",
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(15.dp))

            Button(
                onClick = ({})
            ) {
                Text(
                    text = "Ingresar"
                )
            }
        }*/
        }
    }

}
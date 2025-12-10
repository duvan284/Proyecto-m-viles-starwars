package com.tuusuario.starwarsapi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.tuusuario.starwarsapi.ui.Screens.StarWarsScreen
import com.tuusuario.starwarsapi.ui.navigation.AppNavHost

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppNavHost()
            }

        }
    }

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AppNavHost()
}




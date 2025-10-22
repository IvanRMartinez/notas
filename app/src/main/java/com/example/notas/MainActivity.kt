package com.example.notas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.notas.ui.screens.CrearNotaScreen
import com.example.notas.ui.screens.CrearTareaScreen

import com.example.notas.ui.screens.TipoContenido
import com.example.notas.ui.screens.TipoContenidoScreen
import com.example.notas.ui.theme.NotasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NotasTheme {
                //Toda esta parte es un mismo composable
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Estado para darle control a la pantalla
                    var pantallaActual by remember { mutableStateOf("inicio") }

                    when (pantallaActual) {
                        "inicio" -> {
                            TipoContenidoScreen { tipoSeleccionado ->
                                when (tipoSeleccionado) {
                                    TipoContenido.NOTA -> pantallaActual = "crear_nota"
                                    TipoContenido.TAREA -> pantallaActual = "crear_tarea"
                                }
                            }
                        }
                        "crear_nota" -> {
                            CrearNotaScreen(
                                onBack = { pantallaActual = "inicio" }
                            )
                        }
                        "crear_tarea" -> {
                            CrearTareaScreen(
                                onBack = { pantallaActual = "inicio" }
                            )
                        }
                    }
                }
            }
        }
    }
}



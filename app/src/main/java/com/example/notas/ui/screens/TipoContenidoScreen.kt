package com.example.notas.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TipoContenidoScreen(
    onTipoSeleccionado: (TipoContenido) -> Unit
) {
    var tipoSeleccionado by remember { mutableStateOf(TipoContenido.NOTA) }
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Título
        Text(
            text = "Seleccionar Tipo de Contenido",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // Opciones con RadioButtons (más simple y confiable)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            ListItem(
                headlineContent = { Text("Nota") },
                leadingContent = {
                    RadioButton(
                        selected = tipoSeleccionado == TipoContenido.NOTA,
                        onClick = { tipoSeleccionado = TipoContenido.NOTA }
                    )
                }
            )

            ListItem(
                headlineContent = { Text("Tarea") },
                leadingContent = {
                    RadioButton(
                        selected = tipoSeleccionado == TipoContenido.TAREA,
                        onClick = { tipoSeleccionado = TipoContenido.TAREA }
                    )
                }
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Botón Aceptar
        Button(
            onClick = { onTipoSeleccionado(tipoSeleccionado) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Text(text = "Aceptar")
        }
    }
}

enum class TipoContenido {
    NOTA, TAREA
}
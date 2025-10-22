package com.example.notas.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.util.Date

@Composable
fun CrearTareaScreen(
    onBack: () -> Unit
) {
    var titulo by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var fechaVencimiento by remember { mutableStateOf(Date()) }
    var recordatorios by remember { mutableStateOf(listOf<Date>()) }
    val archivosMultimedia = remember { mutableStateListOf<ArchivoMultimedia>() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(onClick = onBack) {
                Text("Atrás")
            }

            Text("Crear Tarea", style = MaterialTheme.typography.headlineSmall)

            Button(
                onClick = {
                    val nuevaTarea = Tarea(
                        titulo = titulo,
                        descripcion = descripcion,
                        fechaVencimiento = fechaVencimiento,
                        recordatorios = recordatorios,
                        archivos = archivosMultimedia.toList(),
                        completada = false
                    )
                    println("Tarea guardada: $nuevaTarea")
                    onBack()
                },
                enabled = titulo.isNotBlank()
            ) {
                Text("Guardar")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Campo Título
        OutlinedTextField(
            value = titulo,
            onValueChange = { titulo = it },
            label = { Text("Título de la Tarea") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Campo Descripción
        OutlinedTextField(
            value = descripcion,
            onValueChange = { descripcion = it },
            label = { Text("Descripción") },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            maxLines = 5
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Sección Fecha y Hora de Vencimiento
        Text(
            text = "Fecha de Vencimiento",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Información de fecha actual
        Text(
            text = "Fecha seleccionada: ${fechaVencimiento.toString()}",
            style = MaterialTheme.typography.bodySmall
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Botones para fecha y hora
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = {
                // Fecha: Mañana
                val nuevaFecha = Date(System.currentTimeMillis() + 24 * 60 * 60 * 1000)
                fechaVencimiento = nuevaFecha
            }) {
                Text("Mañana")
            }

            Button(onClick = {
                // Fecha: Próxima semana
                val nuevaFecha = Date(System.currentTimeMillis() + 7 * 24 * 60 * 60 * 1000)
                fechaVencimiento = nuevaFecha
            }) {
                Text("Próx. Semana")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Sección Recordatorios
        Text(
            text = "Recordatorios",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Botones para agregar recordatorios
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = {
                // Recordatorio 1 hora antes
                val recordatorio = Date(fechaVencimiento.time - 60 * 60 * 1000)
                recordatorios = recordatorios + recordatorio
            }) {
                Text("1h Antes")
            }

            Button(onClick = {
                // Recordatorio 1 día antes
                val recordatorio = Date(fechaVencimiento.time - 24 * 60 * 60 * 1000)
                recordatorios = recordatorios + recordatorio
            }) {
                Text("1 Día Antes")
            }

            Button(onClick = {
                // Recordatorio 15 minutos antes
                val recordatorio = Date(fechaVencimiento.time - 15 * 60 * 1000)
                recordatorios = recordatorios + recordatorio
            }) {
                Text("15min Antes")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Mostrar recordatorios agregados
        if (recordatorios.isNotEmpty()) {
            Text(
                text = "Recordatorios programados:",
                style = MaterialTheme.typography.titleSmall
            )
            Spacer(modifier = Modifier.height(4.dp))
            recordatorios.forEachIndexed { index, recordatorio ->
                Text(
                    text = "${index + 1}. ${recordatorio.toString()}",
                    style = MaterialTheme.typography.bodySmall
                )
            }

            // Botón para limpiar recordatorios
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = { recordatorios = emptyList() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Text("Limpiar Recordatorios")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Sección Archivos Multimedia (igual que en notas)
        Text(
            text = "Archivos Multimedia",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Botones para agregar multimedia
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = {
                val nuevoArchivo = ArchivoMultimedia(
                    uri = "foto_${System.currentTimeMillis()}",
                    tipo = TipoArchivo.IMAGEN,
                    descripcion = "Foto para tarea"
                )
                archivosMultimedia.add(nuevoArchivo)
            }) {
                Text("Tomar Foto")
            }

            Button(onClick = {
                val nuevoArchivo = ArchivoMultimedia(
                    uri = "archivo_${System.currentTimeMillis()}",
                    tipo = TipoArchivo.IMAGEN,
                    descripcion = "Archivo para tarea"
                )
                archivosMultimedia.add(nuevoArchivo)
            }) {
                Text("Galería")
            }

            Button(onClick = {
                val nuevoArchivo = ArchivoMultimedia(
                    uri = "audio_${System.currentTimeMillis()}",
                    tipo = TipoArchivo.AUDIO,
                    descripcion = "Audio para tarea"
                )
                archivosMultimedia.add(nuevoArchivo)
            }) {
                Text("Grabar Audio")
            }
        }

        // Botón para video
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = {
                val nuevoArchivo = ArchivoMultimedia(
                    uri = "video_${System.currentTimeMillis()}",
                    tipo = TipoArchivo.VIDEO,
                    descripcion = "Video para tarea"
                )
                archivosMultimedia.add(nuevoArchivo)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Tomar Video")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Lista de archivos adjuntos
        if (archivosMultimedia.isNotEmpty()) {
            Text(
                text = "Archivos Adjuntos (${archivosMultimedia.size}):",
                style = MaterialTheme.typography.titleSmall
            )

            Spacer(modifier = Modifier.height(8.dp))

            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(archivosMultimedia) { archivo ->
                    TarjetaArchivo(
                        archivo = archivo,
                        onEliminar = { archivosMultimedia.remove(archivo) },
                        onDescripcionChange = { nuevaDescripcion ->
                            val index = archivosMultimedia.indexOf(archivo)
                            archivosMultimedia[index] = archivo.copy(descripcion = nuevaDescripcion)
                        }
                    )
                }
            }
        }
    }
}

// Modelo de Tarea
data class Tarea(
    val titulo: String = "",
    val descripcion: String = "",
    val fechaVencimiento: Date = Date(),
    val recordatorios: List<Date> = emptyList(),
    val archivos: List<ArchivoMultimedia> = emptyList(),
    val completada: Boolean = false,
    val id: Long = 0
)
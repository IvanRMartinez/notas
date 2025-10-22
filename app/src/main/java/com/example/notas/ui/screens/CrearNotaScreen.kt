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
import androidx.room.util.copy

@Composable
fun CrearNotaScreen(
    onBack: () -> Unit
) {
    var titulo by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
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

            Text("Crear Nota", style = MaterialTheme.typography.headlineSmall)

            Button(
                onClick = {
                    // Guardar la nota
                    val nuevaNota = Nota(
                        titulo = titulo,
                        descripcion = descripcion,
                        archivos = archivosMultimedia.toList(),
                        esTarea = false
                    )
                    println("Nota guardada: $nuevaNota")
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
            label = { Text("Título") },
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

        // Sección Archivos Multimedia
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
            // Tomar Foto
            Button(onClick = {
                // Por implementar: Abrir cámara
                val nuevoArchivo = ArchivoMultimedia(
                    uri = "foto_${System.currentTimeMillis()}",
                    tipo = TipoArchivo.IMAGEN,
                    descripcion = "Foto tomada"
                )
                archivosMultimedia.add(nuevoArchivo)
            }) {
                Text("Tomar Foto")
            }

            // Galería
            Button(onClick = {
                // Por implementar: Abrir galería
                val nuevoArchivo = ArchivoMultimedia(
                    uri = "archivo_${System.currentTimeMillis()}",
                    tipo = TipoArchivo.IMAGEN,
                    descripcion = "Archivo de galería"
                )
                archivosMultimedia.add(nuevoArchivo)
            }) {
                Text("Galería")
            }

            // Grabar Audio
            Button(onClick = {
                // Por implementar: Grabar audio
                val nuevoArchivo = ArchivoMultimedia(
                    uri = "audio_${System.currentTimeMillis()}",
                    tipo = TipoArchivo.AUDIO,
                    descripcion = "Grabación de audio"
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
                // Por implementar: Video
                val nuevoArchivo = ArchivoMultimedia(
                    uri = "video_${System.currentTimeMillis()}",
                    tipo = TipoArchivo.VIDEO,
                    descripcion = "Grabación de video"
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

// Componente para mostrar cada archivo multimedia
@Composable
fun TarjetaArchivo(
    archivo: ArchivoMultimedia,
    onEliminar: () -> Unit,
    onDescripcionChange: (String) -> Unit
) {
    var descripcionArchivo by remember { mutableStateOf(archivo.descripcion) }

    Card(
        modifier = Modifier.width(160.dp)
    ) {
        Column(
            modifier = Modifier.padding(8.dp)
        ) {
            // Miniatura según el tipo de archivo
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .align(Alignment.CenterHorizontally),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = when (archivo.tipo) {
                        TipoArchivo.IMAGEN -> MaterialTheme.colorScheme.primaryContainer
                        TipoArchivo.VIDEO -> MaterialTheme.colorScheme.secondaryContainer
                        TipoArchivo.AUDIO -> MaterialTheme.colorScheme.tertiaryContainer
                    },
                    shape = MaterialTheme.shapes.small
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = when (archivo.tipo) {
                                TipoArchivo.IMAGEN -> "📷"
                                TipoArchivo.VIDEO -> "🎥"
                                TipoArchivo.AUDIO -> "🎤"
                            },
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(
                            text = when (archivo.tipo) {
                                TipoArchivo.IMAGEN -> "IMAGEN"
                                TipoArchivo.VIDEO -> "VIDEO"
                                TipoArchivo.AUDIO -> "AUDIO"
                            },
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Campo descripción del archivo
            OutlinedTextField(
                value = descripcionArchivo,
                onValueChange = {
                    descripcionArchivo = it
                    onDescripcionChange(it)
                },
                label = { Text("Descripción") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Botón eliminar
            Button(
                onClick = onEliminar,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Text("Eliminar")
            }
        }
    }
}

// Modelos de datos necesarios
data class Nota(
    val titulo: String = "",
    val descripcion: String = "",
    val archivos: List<ArchivoMultimedia> = emptyList(),
    val esTarea: Boolean = false,
    val id: Long = 0
)

data class ArchivoMultimedia(
    val uri: String,
    val tipo: TipoArchivo,
    val descripcion: String = ""
)

enum class TipoArchivo {
    IMAGEN, VIDEO, AUDIO
}
package com.example.r5navhost

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/**
 * Pantalla Configuración: opciones de la app con interruptores.
 * El interruptor de tema oscuro sí cambia el tema de toda la app,
 * porque su estado vive en MainActivity y se pasa por parámetro.
 */
@Composable
fun PantallaConfiguracion(
    temaOscuro: Boolean,
    alCambiarTema: (Boolean) -> Unit,
    alVolver: () -> Unit
) {
    var notificaciones by remember { mutableStateOf(true) }
    var ubicacion by remember { mutableStateOf(false) }
    var soloFavoritos by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Configuración",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Ajusta cómo se comporta la app y qué quieres ver.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // Sección: Preferencias
        Text(
            text = "Preferencias",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(8.dp)) {
                OpcionConInterruptor(
                    icono = Icons.Filled.Notifications,
                    titulo = "Notificaciones",
                    descripcion = "Avisos de nuevos lugares y recomendaciones.",
                    activado = notificaciones,
                    alCambiar = { notificaciones = it }
                )
                OpcionConInterruptor(
                    icono = Icons.Filled.DarkMode,
                    titulo = "Tema oscuro",
                    descripcion = "Cambia toda la app a colores oscuros.",
                    activado = temaOscuro,
                    alCambiar = alCambiarTema
                )
                OpcionConInterruptor(
                    icono = Icons.Filled.LocationOn,
                    titulo = "Usar mi ubicación",
                    descripcion = "Ordena los lugares por cercanía a ti.",
                    activado = ubicacion,
                    alCambiar = { ubicacion = it }
                )
                OpcionConInterruptor(
                    icono = Icons.Filled.Star,
                    titulo = "Solo mostrar favoritos",
                    descripcion = "Oculta los lugares que no marcaste.",
                    activado = soloFavoritos,
                    alCambiar = { soloFavoritos = it }
                )
            }
        }

        // Sección: Acerca de
        Text(
            text = "Acerca de",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Info,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Descubre Jalisco",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
                Text(
                    text = "Guía de lugares para visitar en Jalisco, hecha con " +
                        "Jetpack Compose y Navigation (NavHost).",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "Versión 1.0 · R5 - Navegación [NavHost]",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Programación para Dispositivos Móviles · CUVALLES, UdeG",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Alumna: Emily Nohemi Ramirez Ojeda (220501146)",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = alVolver,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Volver")
        }
    }
}

/** Una fila de opción con ícono, título, descripción e interruptor. */
@Composable
fun OpcionConInterruptor(
    icono: ImageVector,
    titulo: String,
    descripcion: String,
    activado: Boolean,
    alCambiar: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icono,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 16.dp)
        ) {
            Text(
                text = titulo,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = descripcion,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Switch(
            checked = activado,
            onCheckedChange = alCambiar
        )
    }
}

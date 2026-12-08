package com.example.r5navhost

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.r5navhost.data.buscarLugarPorId
import com.example.r5navhost.ui.theme.R5NavhostTheme

/**
 * R5 - Navegacion [NavHost]
 * Programacion para Dispositivos Moviles
 * Universidad de Guadalajara - CUVALLES
 * Profesora: Jorge Ernesto Castillo Rizo
 * Alumna: Emily Nohemi Ramirez Ojeda (220501146)
 *
 * App "Descubre Jalisco": guia de lugares para visitar en Jalisco.
 * Demuestra la navegacion con Jetpack Compose Navigation:
 *  - NavHost con 3 destinos (ver navigation/Rutas.kt)
 *  - Inicio: lista de lugares; al tocar uno se navega a Detalles
 *    pasando su id como argumento de la ruta.
 *  - Detalles: muestra la informacion del lugar segun el id recibido.
 *  - Configuracion: opciones con interruptores.
 * El boton de regreso del sistema funciona porque el NavHost
 * gestiona su propio back stack.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // El tema oscuro se guarda aqui arriba para que el
            // interruptor de Configuracion lo aplique de verdad.
            var temaOscuro by remember { mutableStateOf(false) }

            R5NavhostTheme(darkTheme = temaOscuro) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavegacion(
                        temaOscuro = temaOscuro,
                        alCambiarTema = { temaOscuro = it }
                    )
                }
            }
        }
    }
}

/** NavHost principal dentro de un Scaffold con barra superior. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavegacion(
    temaOscuro: Boolean,
    alCambiarTema: (Boolean) -> Unit
) {
    val navController = rememberNavController()
    val entradaActual by navController.currentBackStackEntryAsState()
    val rutaActual = entradaActual?.destination?.route

    // Titulo segun la pantalla visible.
    val titulo = when {
        rutaActual == Destino.Inicio.ruta -> "Descubre Jalisco"
        rutaActual?.startsWith("detalles/") == true -> "Detalles del lugar"
        rutaActual == Destino.Configuracion.ruta -> "Configuración"
        else -> "Descubre Jalisco"
    }
    // La flecha de regreso aparece en Detalles y Configuracion.
    val mostrarAtras = rutaActual != Destino.Inicio.ruta

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(titulo) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ),
                navigationIcon = {
                    if (mostrarAtras) {
                        IconButton(onClick = { navController.navigateUp() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Volver"
                            )
                        }
                    }
                },
                actions = {
                    // Acceso rapido a Configuracion desde cualquier pantalla.
                    if (rutaActual != Destino.Configuracion.ruta) {
                        IconButton(
                            onClick = { navController.navigate(Destino.Configuracion.ruta) }
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Settings,
                                contentDescription = "Configuración"
                            )
                        }
                    }
                }
            )
        }
    ) { paddingInterior ->
        NavHost(
            navController = navController,
            startDestination = Destino.Inicio.ruta,
            modifier = Modifier.padding(paddingInterior)
        ) {
            composable(Destino.Inicio.ruta) {
                PantallaInicio(
                    alElegirLugar = { lugarId ->
                        navController.navigate(Destino.Detalles.crearRuta(lugarId))
                    },
                    alAbrirConfiguracion = {
                        navController.navigate(Destino.Configuracion.ruta)
                    }
                )
            }
            composable(
                route = Destino.Detalles.ruta,
                arguments = listOf(
                    navArgument(Destino.Detalles.ARG_ID) { type = NavType.IntType }
                )
            ) { entrada ->
                val lugarId = entrada.arguments?.getInt(Destino.Detalles.ARG_ID) ?: -1
                val lugar = buscarLugarPorId(lugarId)
                PantallaDetalles(
                    lugar = lugar,
                    alVolver = { navController.navigateUp() },
                    alAbrirConfiguracion = {
                        navController.navigate(Destino.Configuracion.ruta)
                    }
                )
            }
            composable(Destino.Configuracion.ruta) {
                PantallaConfiguracion(
                    temaOscuro = temaOscuro,
                    alCambiarTema = alCambiarTema,
                    alVolver = { navController.navigateUp() }
                )
            }
        }
    }
}

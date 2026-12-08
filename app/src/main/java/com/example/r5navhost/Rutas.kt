package com.example.r5navhost

/**
 * Rutas del NavHost, definidas en un solo lugar para no repetir
 * cadenas por toda la app.
 *
 *  - "inicio"            -> lista de lugares
 *  - "detalles/{lugarId}" -> detalle de un lugar, con su id como argumento
 *  - "configuracion"     -> opciones de la app
 */
sealed class Destino(val ruta: String) {
    data object Inicio : Destino("inicio")

    data object Detalles : Destino("detalles/{lugarId}") {
        const val ARG_ID = "lugarId"

        /** Construye la ruta concreta, p. ej. "detalles/3". */
        fun crearRuta(lugarId: Int): String = "detalles/$lugarId"
    }

    data object Configuracion : Destino("configuracion")
}

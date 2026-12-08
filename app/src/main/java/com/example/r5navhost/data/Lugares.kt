package com.example.r5navhost.data

import androidx.compose.ui.graphics.Color

/**
 * Datos de la app: lugares de Jalisco para visitar.
 * Cada lugar tiene un id unico, que es el argumento que viaja
 * en la ruta "detalles/{lugarId}".
 */
data class Lugar(
    val id: Int,
    val nombre: String,
    val municipio: String,
    val categoria: String,
    val descripcionCorta: String,
    val descripcion: String,
    val mejorEpoca: String,
    val queHacer: List<String>,
    val color: Color
)

val lugares = listOf(
    Lugar(
        id = 1,
        nombre = "Lago de Chapala",
        municipio = "Chapala",
        categoria = "Naturaleza",
        descripcionCorta = "El lago más grande de México, ideal para pasear por el malecón.",
        descripcion = "El lago más grande de México y el corazón de la Ribera de " +
            "Chapala. Su malecón está lleno de restaurantes, artesanías y " +
            "atardeceres que se reflejan en el agua. Desde aquí se puede " +
            "tomar una lancha a la isla de los Alacranes.",
        mejorEpoca = "De noviembre a abril, con clima fresco y seco.",
        queHacer = listOf(
            "Caminar por el malecón y ver el atardecer",
            "Paseo en lancha a la isla de los Alacranes",
            "Probar la charaliza y el pescado blanco"
        ),
        color = Color(0xFF0288D1)
    ),
    Lugar(
        id = 2,
        nombre = "Tequila",
        municipio = "Tequila",
        categoria = "Pueblo Mágico",
        descripcionCorta = "Paisaje agavero Patrimonio Mundial y cuna del tequila.",
        descripcion = "Pueblo Mágico rodeado de campos de agave azul, declarado " +
            "Patrimonio Mundial por la UNESCO. Aquí nació el tequila: se " +
            "pueden visitar destilerías, recorrer los campos en el tren " +
            "José Cuervo Express y probar tequila directo del alambique.",
        mejorEpoca = "Todo el año; de junio a septiembre el agave está más verde.",
        queHacer = listOf(
            "Tour por una destilería con degustación",
            "Recorrido por los campos de agave azul",
            "Visitar la Parroquia de Santiago Apóstol"
        ),
        color = Color(0xFF558B2F)
    ),
    Lugar(
        id = 3,
        nombre = "Centro Histórico de Guadalajara",
        municipio = "Guadalajara",
        categoria = "Ciudad",
        descripcionCorta = "Catedral, plazas y museos en el corazón de la Perla Tapatía.",
        descripcion = "El centro de Guadalajara concentra la Catedral, el Teatro " +
            "Degollado, el Instituto Cultural Cabañas con los murales de " +
            "Orozco y cuatro plazas llenas de vida. Es el punto de partida " +
            "perfecto para conocer la ciudad.",
        mejorEpoca = "De octubre a mayo, fuera de la temporada de lluvias.",
        queHacer = listOf(
            "Ver los murales de Orozco en el Cabañas",
            "Pasear por la Plaza de la Liberación y Los Dos Templos",
            "Cenar tortas ahogadas en el mercado San Juan de Dios"
        ),
        color = Color(0xFF7B1FA2)
    ),
    Lugar(
        id = 4,
        nombre = "Tapalpa",
        municipio = "Tapalpa",
        categoria = "Pueblo Mágico",
        descripcionCorta = "Bosque, niebla y cabañas en la Sierra del Tigre.",
        descripcion = "Pueblo Mágico de montaña, famoso por sus cabañas de madera, " +
            "sus calles empedradas y las Piedras de El Valle, formaciones " +
            "rocosas gigantes en medio del bosque. El clima frío y la " +
            "niebla le dan un ambiente único.",
        mejorEpoca = "De diciembre a febrero, con frío y neblina.",
        queHacer = listOf(
            "Hospedarse en una cabaña del bosque",
            "Visitar las Piedras de El Valle",
            "Probar el borrego al pastor y el ponche de granada"
        ),
        color = Color(0xFF5D4037)
    ),
    Lugar(
        id = 5,
        nombre = "Puerto Vallarta",
        municipio = "Puerto Vallarta",
        categoria = "Playa",
        descripcionCorta = "Malecón, playas y atardeceres en la bahía de Banderas.",
        descripcion = "Destino de playa en la bahía de Banderas, con uno de los " +
            "malecones más bonitos del país, esculturas frente al mar y " +
            "playas para todos los gustos: desde Los Muertos hasta las " +
            "calas escondidas de Las Ánimas y Quimixto.",
        mejorEpoca = "De noviembre a mayo, temporada seca y soleada.",
        queHacer = listOf(
            "Caminar el malecón al atardecer",
            "Tour en lancha a Las Ánimas y Quimixto",
            "Snorkel en Los Arcos"
        ),
        color = Color(0xFF00838F)
    ),
    Lugar(
        id = 6,
        nombre = "Mazamitla",
        municipio = "Mazamitla",
        categoria = "Pueblo Mágico",
        descripcionCorta = "La Suiza Mexicana: bosque, cabañas y cascadas.",
        descripcion = "Conocido como la Suiza Mexicana por sus bosques de pino y " +
            "encino, Mazamitla es el lugar ideal para desconectarse: " +
            "cabañas, tirolesa, cuatrimotos y la cascada El Salto, a " +
            "pocos minutos del pueblo.",
        mejorEpoca = "Todo el año; en invierno se siente el frío de montaña.",
        queHacer = listOf(
            "Tirolesa y puente colgante en el parque de aventura",
            "Caminata a la cascada El Salto",
            "Comprar artesanías de madera en el centro"
        ),
        color = Color(0xFF33691E)
    )
)

/** Busca un lugar por su id; devuelve null si no existe. */
fun buscarLugarPorId(id: Int): Lugar? = lugares.firstOrNull { it.id == id }

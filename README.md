# R5 — Navegación [NavHost]

**Materia:** Programación para Dispositivos Móviles · CUVALLES, UdeG
**Profesor:** Jorge Ernesto Castillo Rizo
**Alumna:** Emily Nohemi Ramirez Ojeda (220501146)

App **"Descubre Jalisco"**: una guía de lugares para visitar en Jalisco
que demuestra la navegación con Jetpack Compose Navigation.

## Qué hace

- **Inicio:** lista de 6 lugares (Chapala, Tequila, Guadalajara, Tapalpa,
  Puerto Vallarta y Mazamitla) con nombre, municipio, categoría y
  descripción corta. Al tocar uno se navega a sus detalles.
- **Detalles:** muestra la información del lugar según el `id` que llega
  como argumento en la ruta `detalles/{lugarId}`: descripción completa,
  mejor época para visitarlo y qué hacer ahí. Si el id no existe, avisa
  que el lugar no fue encontrado.
- **Configuración:** interruptores de notificaciones, tema oscuro (sí
  cambia el tema de toda la app), ubicación y solo favoritos, más una
  sección "Acerca de".

La navegación usa un `NavHost` con las rutas definidas en un solo lugar
(`Rutas.kt`, sealed class `Destino`): `inicio`, `detalles/{lugarId}` y
`configuracion`. Hay barra superior con título según la pantalla, flecha
de regreso y acceso rápido a Configuración. El botón de regreso del
sistema funciona porque el `NavHost` gestiona su propio back stack.

## Estructura del código

- `MainActivity.kt` — `NavHost` dentro de un `Scaffold` con `TopAppBar`.
- `Rutas.kt` — rutas en una sealed class `Destino`.
- `data/Lugares.kt` — modelo `Lugar` y la lista de lugares.
- `PantallaInicio.kt`, `PantallaDetalles.kt`, `PantallaConfiguracion.kt`
  — una pantalla por archivo.
- `ui/theme/` — tema Material 3 (`Color.kt`, `Theme.kt`, `Type.kt`).

## Cómo abrirlo

1. En Android Studio: **File → Open** y elige esta carpeta.
2. Espera a que termine el **Sync de Gradle**.
3. Corre la app con **Run** (emulador o dispositivo).

Versiones: AGP 8.2.2, Kotlin 1.9.24, Compose BOM 2024.09.00,
`navigation-compose` 2.7.7, compileSdk 34, minSdk 24.

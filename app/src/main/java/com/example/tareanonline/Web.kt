package com.example.tareanonline

// Datos de un sitio web sobre programacion Android/Kotlin
// Serializable para poder pasar la lista a los fragments en un Bundle
data class Web(
    val nombre: String,
    val enlace: String,
    val descripcion: String,
    val email: String,
    val icono: Int // id del drawable que hace de foto del sitio
) : java.io.Serializable

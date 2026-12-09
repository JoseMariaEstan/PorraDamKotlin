package org.elcampico.porra_dam.data.model

// El color se guarda como número ARGB (ej. 0xFFB3261E) y en la UI se usa con Color(equipo.color)
data class Equipo(
    val nombre: String = "",
    val iniciales: String = "",
    val color: Long = 0xFF607D8B
)

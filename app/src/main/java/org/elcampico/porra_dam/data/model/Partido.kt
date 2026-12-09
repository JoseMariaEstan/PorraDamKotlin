package org.elcampico.porra_dam.data.model

import kotlin.math.sign

data class Pronostico(
    val local: Int = 0,
    val visitante: Int = 0
)

data class Partido(
    val id: String = "",
    val jornada: Int = 0,
    val local: Equipo = Equipo(),
    val visitante: Equipo = Equipo(),
    val golesLocal: Int? = null,          // null = aún no se ha jugado
    val golesVisitante: Int? = null,
    val pronostico: Pronostico? = null    // null = sin pronóstico
) {
    val jugado: Boolean
        get() = golesLocal != null && golesVisitante != null

    // Resultado exacto = 8 puntos, acertar quién gana (o empate) = 2, fallar = 0
    // null si el partido no se ha jugado o no hay pronóstico
    val puntos: Int?
        get() {
            if (golesLocal == null || golesVisitante == null || pronostico == null) return null
            return when {
                pronostico.local == golesLocal && pronostico.visitante == golesVisitante -> 8
                (pronostico.local - pronostico.visitante).sign == (golesLocal - golesVisitante).sign -> 2
                else -> 0
            }
        }
}

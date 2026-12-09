package org.elcampico.porra_dam.data

import org.elcampico.porra_dam.data.model.Equipo
import org.elcampico.porra_dam.data.model.Participante
import org.elcampico.porra_dam.data.model.Partido
import org.elcampico.porra_dam.data.model.Pronostico

// Datos fijos para las @Preview (la app de verdad carga los .json de assets)
object DatosdePrueba {
    private val marina = Equipo("Atlético Marina", "AM", 0xFFB3261E)
    private val racing = Equipo("Racing Costa", "RC", 0xFF1565C0)
    private val huerta = Equipo("UD Huerta", "UH", 0xFF2E7D32)

    val jornada = listOf(
        Partido("j2p1", 2, marina, huerta, pronostico = Pronostico(2, 1)),
        Partido("j2p2", 2, racing, huerta)
    )

    val resultados = listOf(
        Partido("j1p1", 1, marina, racing, golesLocal = 2, golesVisitante = 1, pronostico = Pronostico(2, 1)),
        Partido("j1p2", 1, huerta, racing, golesLocal = 0, golesVisitante = 3, pronostico = Pronostico(1, 1)),
        Partido("j1p3", 1, racing, marina, pronostico = Pronostico(1, 0))
    )

    val participantes = listOf(
        Participante("1", "Lucía", 34),
        Participante("2", "Hugo", 31),
        Participante(Participante.ID_YO, "JM", 26)
    )
}

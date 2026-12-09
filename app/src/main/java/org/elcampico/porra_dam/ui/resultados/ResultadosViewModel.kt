package org.elcampico.porra_dam.ui.resultados

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import org.elcampico.porra_dam.data.model.Partido

enum class FiltroResultado(val etiqueta: String) {
    TODOS("Todos"),
    ACERTADOS("Acertados"),
    FALLADOS("Fallados"),
    SIN_JUGAR("Sin jugar")
}

class ResultadosViewModel : ViewModel() {
    val partidos = mutableStateListOf<Partido>()
    private var cargado = false

    var filtro by mutableStateOf(FiltroResultado.TODOS)
        private set

    val visibles: List<Partido>
        get() = when (filtro) {
            FiltroResultado.TODOS -> partidos
            FiltroResultado.ACERTADOS -> partidos.filter { (it.puntos ?: 0) > 0 }
            FiltroResultado.FALLADOS -> partidos.filter { it.jugado && (it.puntos ?: 0) == 0 }
            FiltroResultado.SIN_JUGAR -> partidos.filter { !it.jugado }
        }

    val totalPuntos: Int
        get() = partidos.sumOf { it.puntos ?: 0 }

    val numeroJornada: Int
        get() = partidos.firstOrNull()?.jornada ?: 0

    fun cargar(lista: List<Partido>) {
        if (cargado) return     // ya se cargó
        partidos.addAll(lista)
        cargado = true
    }

    fun filtrar(nuevo: FiltroResultado) {
        filtro = nuevo
    }
}

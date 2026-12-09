package org.elcampico.porra_dam.ui.jornada

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import org.elcampico.porra_dam.data.model.Partido
import org.elcampico.porra_dam.data.model.Pronostico

enum class FiltroJornada(val etiqueta: String) {
    TODOS("Todos"),
    PENDIENTES("Sin pronóstico"),
    HECHOS("Con pronóstico")
}

class JornadaViewModel : ViewModel() {
    val partidos = mutableStateListOf<Partido>()   // los partidos de la jornada con mi pronóstico
    private var cargado = false

    var filtro by mutableStateOf(FiltroJornada.TODOS)
        private set
    var guardado by mutableStateOf(false)           // para enseñar "Pronósticos guardados"
        private set

    val visibles: List<Partido>
        get() = when (filtro) {
            FiltroJornada.TODOS -> partidos
            FiltroJornada.PENDIENTES -> partidos.filter { it.pronostico == null }
            FiltroJornada.HECHOS -> partidos.filter { it.pronostico != null }
        }

    val hechos: Int
        get() = partidos.count { it.pronostico != null }

    val numeroJornada: Int
        get() = partidos.firstOrNull()?.jornada ?: 0

    fun cargar(lista: List<Partido>) {
        if (cargado) return     // ya se cargó
        partidos.addAll(lista)
        cargado = true
    }

    fun filtrar(nuevo: FiltroJornada) {
        filtro = nuevo
    }

    // Editar: cambiar los goles del pronóstico (si no había, se crea uno 0 - 0)
    fun cambiarLocal(partido: Partido, goles: Int) {
        val actual = partido.pronostico ?: Pronostico()
        actualizar(partido.copy(pronostico = actual.copy(local = goles.coerceIn(0, 9))))
    }

    fun cambiarVisitante(partido: Partido, goles: Int) {
        val actual = partido.pronostico ?: Pronostico()
        actualizar(partido.copy(pronostico = actual.copy(visitante = goles.coerceIn(0, 9))))
    }

    // Borrar: el partido se queda, pero sin pronóstico
    fun borrarPronostico(partido: Partido) {
        actualizar(partido.copy(pronostico = null))
    }

    fun guardar() {
        guardado = true
    }

    private fun actualizar(nuevo: Partido) {
        val i = partidos.indexOfFirst { it.id == nuevo.id }
        if (i != -1) partidos[i] = nuevo
        guardado = false
    }
}

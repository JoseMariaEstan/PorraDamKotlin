package org.elcampico.porra_dam.ui.clasificacion

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import org.elcampico.porra_dam.data.model.Participante
import java.util.UUID
import kotlin.math.abs

enum class FiltroClasificacion(val etiqueta: String) {
    TODOS("Todos"),
    PODIO("Podio"),
    CERCA("Cerca de mí")
}

class ClasificacionViewModel : ViewModel() {
    val participantes = mutableStateListOf<Participante>()
    private var cargado = false

    var formulario by mutableStateOf(Participante())   // lo que se escribe (nuevo o editando)
        private set
    var filtro by mutableStateOf(FiltroClasificacion.TODOS)
        private set
    var busqueda by mutableStateOf("")
        private set

    // Si el formulario tiene id, estamos editando uno que ya existe
    val editando: Boolean
        get() = formulario.id.isNotBlank()

    val sePuedeGuardar: Boolean
        get() = formulario.alias.isNotBlank()

    // Ordenada por puntos; el index de cada fila es su puesto - 1
    val visibles: List<IndexedValue<Participante>>
        get() {
            val ranking = participantes.sortedByDescending { it.puntos }.withIndex().toList()
            val miPuesto = ranking.indexOfFirst { it.value.esYo }
            return ranking
                .filter { fila ->
                    when (filtro) {
                        FiltroClasificacion.TODOS -> true
                        FiltroClasificacion.PODIO -> fila.index < 3
                        FiltroClasificacion.CERCA -> miPuesto != -1 && abs(fila.index - miPuesto) <= 2
                    }
                }
                .filter { it.value.alias.contains(busqueda.trim(), ignoreCase = true) }
        }

    // El participante con id "yo" del JSON pasa a llamarse como el alias de la bienvenida
    fun cargar(lista: List<Participante>, alias: String) {
        if (cargado) return     // ya se cargó
        participantes.addAll(lista.map { if (it.esYo) it.copy(alias = alias) else it })
        cargado = true
    }

    fun cambiar(nuevo: Participante) {
        formulario = nuevo
    }

    fun guardar() {
        if (!sePuedeGuardar) return
        if (editando) {
            val i = participantes.indexOfFirst { it.id == formulario.id }
            if (i != -1) participantes[i] = formulario
        } else {
            participantes.add(formulario.copy(id = UUID.randomUUID().toString()))
        }
        formulario = Participante()     // y el formulario queda vacío
    }

    fun limpiar() {
        formulario = Participante()
    }

    fun editar(participante: Participante) {
        formulario = participante       // se carga en el formulario para cambiarlo
    }

    fun borrar(participante: Participante) {
        participantes.remove(participante)
        if (formulario.id == participante.id) limpiar()
    }

    fun buscar(texto: String) {
        busqueda = texto
    }

    fun filtrar(nuevo: FiltroClasificacion) {
        filtro = nuevo
    }
}

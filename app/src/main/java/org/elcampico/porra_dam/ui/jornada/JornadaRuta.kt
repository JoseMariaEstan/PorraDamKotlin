package org.elcampico.porra_dam.ui.jornada

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import org.elcampico.porra_dam.data.leerPartidos
import org.elcampico.porra_dam.screens.Jornada

@Composable
fun JornadaRuta(
    alias: String,
    modifier: Modifier = Modifier,
    vm: JornadaViewModel = viewModel()
) {
    val contexto = LocalContext.current
    LaunchedEffect(Unit) {
        vm.cargar(leerPartidos(contexto, "jornada.json"))
    }
    Jornada(
        alias = alias,
        numeroJornada = vm.numeroJornada,
        partidos = vm.visibles,
        hechos = vm.hechos,
        total = vm.partidos.size,
        filtro = vm.filtro,
        guardado = vm.guardado,
        onFiltro = vm::filtrar,
        onCambioLocal = vm::cambiarLocal,
        onCambioVisitante = vm::cambiarVisitante,
        onBorrar = vm::borrarPronostico,
        onGuardar = vm::guardar,
        modifier = modifier
    )
}

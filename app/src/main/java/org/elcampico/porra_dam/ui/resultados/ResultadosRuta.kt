package org.elcampico.porra_dam.ui.resultados

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import org.elcampico.porra_dam.data.leerPartidos
import org.elcampico.porra_dam.screens.Resultados

@Composable
fun ResultadosRuta(
    modifier: Modifier = Modifier,
    vm: ResultadosViewModel = viewModel()
) {
    val contexto = LocalContext.current
    LaunchedEffect(Unit) {
        vm.cargar(leerPartidos(contexto, "resultados.json"))
    }
    Resultados(
        numeroJornada = vm.numeroJornada,
        partidos = vm.visibles,
        totalPuntos = vm.totalPuntos,
        filtro = vm.filtro,
        onFiltro = vm::filtrar,
        modifier = modifier
    )
}

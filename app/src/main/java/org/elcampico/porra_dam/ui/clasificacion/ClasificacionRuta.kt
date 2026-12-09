package org.elcampico.porra_dam.ui.clasificacion

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import org.elcampico.porra_dam.data.leerParticipantes
import org.elcampico.porra_dam.screens.Clasificacion

@Composable
fun ClasificacionRuta(
    alias: String,
    modifier: Modifier = Modifier,
    vm: ClasificacionViewModel = viewModel()
) {
    val contexto = LocalContext.current
    LaunchedEffect(Unit) {
        vm.cargar(leerParticipantes(contexto), alias)
    }
    Clasificacion(
        filas = vm.visibles,
        total = vm.participantes.size,
        formulario = vm.formulario,
        editando = vm.editando,
        sePuedeGuardar = vm.sePuedeGuardar,
        busqueda = vm.busqueda,
        filtro = vm.filtro,
        onCambio = vm::cambiar,
        onGuardar = vm::guardar,
        onLimpiar = vm::limpiar,
        onBuscar = vm::buscar,
        onFiltro = vm::filtrar,
        onEditar = vm::editar,
        onBorrar = vm::borrar,
        modifier = modifier
    )
}

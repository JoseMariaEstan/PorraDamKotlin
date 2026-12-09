package org.elcampico.porra_dam.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.elcampico.porra_dam.data.DatosdePrueba
import org.elcampico.porra_dam.data.model.Participante
import org.elcampico.porra_dam.ui.clasificacion.FiltroClasificacion
import org.elcampico.porra_dam.ui.componentes.FilaClasificacion
import org.elcampico.porra_dam.ui.componentes.FiltroChips
import org.elcampico.porra_dam.ui.theme.Porra_damTheme

@Composable
fun Clasificacion(
    filas: List<IndexedValue<Participante>>,   // index = puesto - 1
    total: Int,
    formulario: Participante,
    editando: Boolean,
    sePuedeGuardar: Boolean,
    busqueda: String,
    filtro: FiltroClasificacion,
    onCambio: (Participante) -> Unit,
    onGuardar: () -> Unit,
    onLimpiar: () -> Unit,
    onBuscar: (String) -> Unit,
    onFiltro: (FiltroClasificacion) -> Unit,
    onEditar: (Participante) -> Unit,
    onBorrar: (Participante) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Column {
                Text(
                    text = "Clasificación general",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "$total participantes",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        item {
            FormularioParticipante(
                participante = formulario,
                editando = editando,
                sePuedeGuardar = sePuedeGuardar,
                onCambio = onCambio,
                onGuardar = onGuardar,
                onLimpiar = onLimpiar
            )
        }
        item {
            OutlinedTextField(
                value = busqueda,
                onValueChange = onBuscar,
                label = { Text("Buscar por alias") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
        }
        item {
            FiltroChips(
                opciones = FiltroClasificacion.entries,
                seleccionado = filtro,
                etiqueta = { it.etiqueta },
                onElegir = onFiltro
            )
        }
        if (filas.isEmpty()) {
            item { Text("Nadie coincide con el filtro") }
        }
        items(filas, key = { it.value.id }) { fila ->
            val participante = fila.value
            FilaClasificacion(
                posicion = fila.index + 1,
                alias = participante.alias,
                puntos = participante.puntos,
                esYo = participante.esYo,
                onEditar = { onEditar(participante) },
                // A uno mismo no se le deja borrarse de la porra
                onBorrar = if (participante.esYo) null else ({ onBorrar(participante) })
            )
        }
    }
}

// Igual que PantallaAltaSocio: sirve para añadir uno nuevo y para editar uno existente
@Composable
private fun FormularioParticipante(
    participante: Participante,
    editando: Boolean,
    sePuedeGuardar: Boolean,
    onCambio: (Participante) -> Unit,
    onGuardar: () -> Unit,
    onLimpiar: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = if (editando) "Editar participante" else "Nuevo participante",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            OutlinedTextField(
                value = participante.alias,
                onValueChange = { onCambio(participante.copy(alias = it)) },
                label = { Text("Alias") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = if (participante.puntos == 0) "" else participante.puntos.toString(),
                onValueChange = { texto ->
                    onCambio(participante.copy(puntos = texto.filter { it.isDigit() }.take(4).toIntOrNull() ?: 0))
                },
                label = { Text("Puntos") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = onGuardar, enabled = sePuedeGuardar) {
                    Text(if (editando) "Guardar cambios" else "Añadir")
                }
                OutlinedButton(onClick = onLimpiar) {
                    Text(if (editando) "Cancelar" else "Limpiar")
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ClasificacionPreview() {
    Porra_damTheme {
        Clasificacion(
            filas = DatosdePrueba.participantes.sortedByDescending { it.puntos }.withIndex().toList(),
            total = 3,
            formulario = Participante(),
            editando = false,
            sePuedeGuardar = false,
            busqueda = "",
            filtro = FiltroClasificacion.TODOS,
            onCambio = {},
            onGuardar = {},
            onLimpiar = {},
            onBuscar = {},
            onFiltro = {},
            onEditar = {},
            onBorrar = {}
        )
    }
}

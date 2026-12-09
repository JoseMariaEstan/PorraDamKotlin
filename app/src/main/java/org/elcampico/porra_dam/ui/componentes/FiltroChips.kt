package org.elcampico.porra_dam.ui.componentes

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.elcampico.porra_dam.ui.jornada.FiltroJornada
import org.elcampico.porra_dam.ui.theme.Porra_damTheme

// Fila de FilterChip que sirve para cualquier enum de filtros (FiltroJornada, FiltroResultado...)
@Composable
fun <T> FiltroChips(
    opciones: List<T>,
    seleccionado: T,
    etiqueta: (T) -> String,
    onElegir: (T) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        opciones.forEach { opcion ->
            FilterChip(
                selected = opcion == seleccionado,
                onClick = { onElegir(opcion) },
                label = { Text(etiqueta(opcion)) }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FiltroChipsPreview() {
    Porra_damTheme {
        FiltroChips(
            opciones = FiltroJornada.entries,
            seleccionado = FiltroJornada.TODOS,
            etiqueta = { it.etiqueta },
            onElegir = {}
        )
    }
}

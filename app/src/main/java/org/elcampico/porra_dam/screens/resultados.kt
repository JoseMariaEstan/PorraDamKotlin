package org.elcampico.porra_dam.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.elcampico.porra_dam.data.DatosdePrueba
import org.elcampico.porra_dam.data.model.Partido
import org.elcampico.porra_dam.ui.componentes.FiltroChips
import org.elcampico.porra_dam.ui.componentes.PartidoResultadoCard
import org.elcampico.porra_dam.ui.resultados.FiltroResultado
import org.elcampico.porra_dam.ui.theme.Porra_damTheme

@Composable
fun Resultados(
    numeroJornada: Int,
    partidos: List<Partido>,
    totalPuntos: Int,
    filtro: FiltroResultado,
    onFiltro: (FiltroResultado) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column {
                Text(
                    text = "Jornada $numeroJornada",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Has sumado $totalPuntos puntos",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        item {
            FiltroChips(
                opciones = FiltroResultado.entries,
                seleccionado = filtro,
                etiqueta = { it.etiqueta },
                onElegir = onFiltro
            )
        }
        if (partidos.isEmpty()) {
            item { Text("No hay partidos con este filtro") }
        }
        items(partidos, key = { it.id }) { partido ->
            PartidoResultadoCard(partido = partido)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ResultadosPreview() {
    Porra_damTheme {
        Resultados(
            numeroJornada = 1,
            partidos = DatosdePrueba.resultados,
            totalPuntos = 8,
            filtro = FiltroResultado.TODOS,
            onFiltro = {}
        )
    }
}

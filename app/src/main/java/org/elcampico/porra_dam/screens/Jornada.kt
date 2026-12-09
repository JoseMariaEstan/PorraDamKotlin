package org.elcampico.porra_dam.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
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
import org.elcampico.porra_dam.ui.componentes.PartidoCard
import org.elcampico.porra_dam.ui.jornada.FiltroJornada
import org.elcampico.porra_dam.ui.theme.Porra_damTheme

// Pantalla sin estado: todo lo recibe de JornadaRuta (que lo saca del ViewModel)
@Composable
fun Jornada(
    alias: String,
    numeroJornada: Int,
    partidos: List<Partido>,
    hechos: Int,
    total: Int,
    filtro: FiltroJornada,
    guardado: Boolean,
    onFiltro: (FiltroJornada) -> Unit,
    onCambioLocal: (Partido, Int) -> Unit,
    onCambioVisitante: (Partido, Int) -> Unit,
    onBorrar: (Partido) -> Unit,
    onGuardar: () -> Unit,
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
                    text = "Hola, $alias. Llevas $hechos de $total pronósticos.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        item {
            FiltroChips(
                opciones = FiltroJornada.entries,
                seleccionado = filtro,
                etiqueta = { it.etiqueta },
                onElegir = onFiltro
            )
        }
        if (partidos.isEmpty()) {
            item { Text("No hay partidos con este filtro") }
        }
        items(partidos, key = { it.id }) { partido ->
            PartidoCard(
                partido = partido,
                onCambioLocal = { goles -> onCambioLocal(partido, goles) },
                onCambioVisitante = { goles -> onCambioVisitante(partido, goles) },
                onBorrar = { onBorrar(partido) }
            )
        }
        item {
            Button(
                onClick = onGuardar,
                enabled = hechos > 0,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Icon(
                    if (guardado) Icons.Default.CheckCircle else Icons.Default.Save,
                    contentDescription = null
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = if (guardado) "Pronósticos guardados" else "Guardar pronósticos",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun JornadaPreview() {
    Porra_damTheme {
        Jornada(
            alias = "JM",
            numeroJornada = 2,
            partidos = DatosdePrueba.jornada,
            hechos = 1,
            total = 2,
            filtro = FiltroJornada.TODOS,
            guardado = false,
            onFiltro = {},
            onCambioLocal = { _, _ -> },
            onCambioVisitante = { _, _ -> },
            onBorrar = {},
            onGuardar = {}
        )
    }
}

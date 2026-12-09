package org.elcampico.porra_dam.ui.componentes

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.elcampico.porra_dam.R
import org.elcampico.porra_dam.data.DatosdePrueba
import org.elcampico.porra_dam.data.model.Equipo
import org.elcampico.porra_dam.data.model.Partido
import org.elcampico.porra_dam.ui.theme.Porra_damTheme

@Composable
fun PartidoResultadoCard(
    partido: Partido,
    modifier: Modifier = Modifier
) {
    val pronostico = partido.pronostico
    val puntos = partido.puntos
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                FilaResultado(partido.local, partido.golesLocal)
                FilaResultado(partido.visitante, partido.golesVisitante)
                Text(
                    text = when {
                        pronostico == null -> stringResource(R.string.sin_pronostico)
                        !partido.jugado -> stringResource(R.string.tu_porra, pronostico.local, pronostico.visitante) + " · aún no se ha jugado"
                        else -> stringResource(R.string.tu_porra, pronostico.local, pronostico.visitante)
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = puntos?.let { "+$it" } ?: "–",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = if ((puntos ?: 0) > 0) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun FilaResultado(equipo: Equipo, goles: Int?) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        EscudoEquipo(equipo.iniciales, Color(equipo.color), tamano = 28.dp)
        Text(equipo.nombre, modifier = Modifier.weight(1f))
        Text(goles?.toString() ?: "-", fontWeight = FontWeight.Bold)
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun PartidoResultadoCardPreview() {
    Porra_damTheme {
        PartidoResultadoCard(
            partido = DatosdePrueba.resultados.first(),
            modifier = Modifier.padding(16.dp)
        )
    }
}

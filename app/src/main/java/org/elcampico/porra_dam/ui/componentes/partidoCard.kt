package org.elcampico.porra_dam.ui.componentes

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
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
fun PartidoCard(
    partido: Partido,
    onCambioLocal: (Int) -> Unit,
    onCambioVisitante: (Int) -> Unit,
    onBorrar: () -> Unit,
    modifier: Modifier = Modifier
) {
    val pronostico = partido.pronostico
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FilaEquipoSelector(partido.local, pronostico?.local ?: 0, onCambioLocal)
            HorizontalDivider()
            FilaEquipoSelector(partido.visitante, pronostico?.visitante ?: 0, onCambioVisitante)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = if (pronostico != null)
                        stringResource(R.string.tu_porra, pronostico.local, pronostico.visitante)
                    else stringResource(R.string.sin_pronostico),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )
                TextButton(onClick = onBorrar, enabled = pronostico != null) {
                    Icon(Icons.Default.Delete, contentDescription = null)
                    Spacer(Modifier.width(4.dp))
                    Text("Borrar")
                }
            }
        }
    }
}

@Composable
private fun FilaEquipoSelector(
    equipo: Equipo,
    goles: Int,
    onCambio: (Int) -> Unit
) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        EscudoEquipo(equipo.iniciales, Color(equipo.color))
        Spacer(Modifier.width(12.dp))
        Text(
            text = equipo.nombre,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.weight(1f)
        )
        MarcadorSelector(goles = goles, onCambio = onCambio)
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun PartidoCardPreview() {
    Porra_damTheme {
        PartidoCard(
            partido = DatosdePrueba.jornada.first(),
            onCambioLocal = {},
            onCambioVisitante = {},
            onBorrar = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

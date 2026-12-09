package org.elcampico.porra_dam.data

import android.content.Context
import org.elcampico.porra_dam.data.model.Equipo
import org.elcampico.porra_dam.data.model.Participante
import org.elcampico.porra_dam.data.model.Partido
import org.elcampico.porra_dam.data.model.Pronostico
import org.json.JSONArray
import org.json.JSONObject

// Lee un archivo de la carpeta assets entero como texto
private fun leerTexto(contexto: Context, archivo: String): String =
    contexto.assets.open(archivo)
        .bufferedReader()
        .use { it.readText() }

// Cada equipo viene como un objeto dentro del partido: { "nombre", "iniciales", "color" }
private fun leerEquipo(objeto: JSONObject): Equipo =
    Equipo(
        nombre = objeto.getString("nombre"),
        iniciales = objeto.getString("iniciales"),
        color = objeto.getString("color").toLong(16)
    )

// Si la clave no está o vale null en el JSON, devuelve null
private fun leerGoles(objeto: JSONObject, clave: String): Int? =
    if (objeto.isNull(clave)) null else objeto.getInt(clave)

fun leerPartidos(contexto: Context, archivo: String): List<Partido> {
    val array = JSONArray(leerTexto(contexto, archivo))

    return List(array.length()) { i ->
        val objeto = array.getJSONObject(i)
        val pronostico = objeto.optJSONObject("pronostico")   // null si no hay
        Partido(
            id = objeto.getString("id"),
            jornada = objeto.getInt("jornada"),
            local = leerEquipo(objeto.getJSONObject("local")),
            visitante = leerEquipo(objeto.getJSONObject("visitante")),
            golesLocal = leerGoles(objeto, "golesLocal"),
            golesVisitante = leerGoles(objeto, "golesVisitante"),
            pronostico = pronostico?.let {
                Pronostico(local = it.getInt("local"), visitante = it.getInt("visitante"))
            }
        )
    }
}

fun leerParticipantes(contexto: Context): List<Participante> {
    val array = JSONArray(leerTexto(contexto, "participantes.json"))

    return List(array.length()) { i ->
        val objeto = array.getJSONObject(i)
        Participante(
            id = objeto.getString("id"),
            alias = objeto.getString("alias"),
            puntos = objeto.getInt("puntos")
        )
    }
}

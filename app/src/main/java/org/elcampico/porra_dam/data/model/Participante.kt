package org.elcampico.porra_dam.data.model

data class Participante(
    val id: String = "",
    val alias: String = "",
    val puntos: Int = 0
) {
    val esYo: Boolean
        get() = id == ID_YO

    companion object {
        const val ID_YO = "yo"   // en participantes.json el usuario de la app lleva este id
    }
}

package com.example.android1

interface Reproducible {
    fun play(): String
    fun pause(): String
}

class Cancion(val titulo: String, val artista: String) : Reproducible {
    override fun play(): String = "Reproduciendo canción: '$titulo' de $artista"
    override fun pause(): String = "Canción pausada: '$titulo'"
}

class Video(val titulo: String, val duracionMin: Int) : Reproducible {
    override fun play(): String = "Reproduciendo video: '$titulo' ($duracionMin min)"
    override fun pause(): String = "Video pausado: '$titulo'"
}

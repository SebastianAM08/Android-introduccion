package com.example.android1

enum class Nivel(val puntos: Int) {
    BAJO(10),
    MEDIO(50),
    ALTO(100);

    fun esMayorQue(nivel: Nivel): Boolean {
        return this.puntos > nivel.puntos
    }
}

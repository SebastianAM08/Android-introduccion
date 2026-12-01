package com.example.android1

class Persona(val nombre: String, val edad: Int) {
    fun presentarse(): String {
        return "Hola, soy $nombre y tengo $edad años"
    }
}

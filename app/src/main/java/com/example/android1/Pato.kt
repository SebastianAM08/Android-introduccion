package com.example.android1

interface Volador {
    fun volar(): String
}

interface Nadador {
    fun nadar(): String
}

class Pato(val nombre: String = "Donald") : Volador, Nadador {
    override fun volar(): String = "$nombre está volando sobre el lago."
    override fun nadar(): String = "$nombre está nadando en el agua."
}

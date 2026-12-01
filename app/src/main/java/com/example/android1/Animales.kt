package com.example.android1

open class Animal(val nombre: String) {
    open fun hacerSonido(): String = "Sonido genérico de animal"
}

class Perro(nombre: String = "Perro") : Animal(nombre) {
    override fun hacerSonido(): String = "Guau"
}

class Gato(nombre: String = "Gato") : Animal(nombre) {
    override fun hacerSonido(): String = "Miau"
}

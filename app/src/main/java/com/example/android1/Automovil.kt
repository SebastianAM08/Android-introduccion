package com.example.android1

class Automovil(val marca: String, val modelo: String, val anio: Int) {
    constructor(marca: String, modelo: String) : this(marca, modelo, 2025)

    fun describir(): String {
        return "Automóvil: $marca $modelo ($anio)"
    }
}

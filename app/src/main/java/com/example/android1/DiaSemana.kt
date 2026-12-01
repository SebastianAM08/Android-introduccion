package com.example.android1

enum class DiaSemana {
    LUNES,
    MARTES,
    MIERCOLES,
    JUEVES,
    VIERNES,
    SABADO,
    DOMINGO;

    companion object {
        fun desdeNumero(numero: Int): DiaSemana? {
            return if (numero in 1..7) values()[numero - 1] else null
        }
    }
}

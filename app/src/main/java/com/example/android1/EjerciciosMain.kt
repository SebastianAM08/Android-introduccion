package com.example.android1

object EjerciciosRunner {

    fun ejecutarEjercicio1(): String {
        val persona = Persona("Ana", 25)
        return "--- Ejercicio 1: Clase Persona ---\n${persona.presentarse()}"
    }

    fun ejecutarEjercicio2(): String {
        val auto1 = Automovil("Toyota", "Corolla", 2022)
        val auto2 = Automovil("Mazda", "CX-5")
        return buildString {
            appendLine("--- Ejercicio 2: Clase Automóvil ---")
            appendLine("Constructor primario: ${auto1.describir()}")
            append("Constructor secundario (año por defecto 2025): ${auto2.describir()}")
        }
    }

    fun ejecutarEjercicio3(): String {
        val animales: List<Animal> = listOf(Perro("Firulais"), Gato("Michi"), Perro("Rex"))
        return buildString {
            appendLine("--- Ejercicio 3: Herencia Animal ---")
            animales.forEach { animal ->
                appendLine("${animal.nombre} dice: ${animal.hacerSonido()}")
            }
        }.trimEnd()
    }

    fun ejecutarEjercicio4(): String {
        val libro1 = Libro("Cien años de soledad", "Gabriel García Márquez", 1967)
        val libro2 = Libro("Clean Code", "Robert C. Martin", 2008)
        val libro1Reedicion = libro1.copy(anio = 2024)
        return buildString {
            appendLine("--- Ejercicio 4: Data class Libro ---")
            appendLine("Libro 1: $libro1")
            appendLine("Libro 2: $libro2")
            append("Copia de Libro 1 con año modificado: $libro1Reedicion")
        }
    }

    fun ejecutarEjercicio5(): String {
        val lista: List<Reproducible> = listOf(
            Cancion("Bohemian Rhapsody", "Queen"),
            Video("Curso de Kotlin en Android", 45)
        )
        return buildString {
            appendLine("--- Ejercicio 5: Interfaz Reproducible ---")
            lista.forEach { item ->
                appendLine(item.play())
                appendLine(item.pause())
            }
        }.trimEnd()
    }

    fun ejecutarEjercicio6(): String {
        val repoStrings = RepositorioMemoria<String>()
        repoStrings.agregar("Kotlin")
        repoStrings.agregar("Android")
        repoStrings.agregar("Gradle")
        val obtenidoStr = repoStrings.obtener(1)
        repoStrings.eliminar(0)

        val repoLibros = RepositorioMemoria<Libro>()
        repoLibros.agregar(Libro("El Principito", "Antoine de Saint-Exupéry", 1943))
        repoLibros.agregar(Libro("1984", "George Orwell", 1949))
        val obtenidoLibro = repoLibros.obtener(0)

        return buildString {
            appendLine("--- Ejercicio 6: Repositorio Genérico ---")
            appendLine("Repositorio<String> -> obtener(1): $obtenidoStr")
            appendLine("Tras eliminar índice 0, tamaño: ${repoStrings.tamano()}, elementos: ${repoStrings.listarTodos()}")
            appendLine("Repositorio<Libro> -> obtener(0): $obtenidoLibro")
            append("Tamaño repoLibros: ${repoLibros.tamano()}")
        }
    }

    fun ejecutarEjercicio7(): String {
        val pato = Pato("Lucas")
        return buildString {
            appendLine("--- Ejercicio 7: Múltiples Interfaces (Pato) ---")
            appendLine(pato.volar())
            append(pato.nadar())
        }
    }

    fun ejecutarEjercicio8(numero: Int): String {
        val dia = DiaSemana.desdeNumero(numero)
        return buildString {
            appendLine("--- Ejercicio 8: Enum DiaSemana ---")
            if (dia != null) {
                append("El día número $numero corresponde a: $dia")
            } else {
                append("Número inválido ($numero). Ingresa un valor entre 1 y 7.")
            }
        }
    }

    fun ejecutarEjercicio9(): String {
        return buildString {
            appendLine("--- Ejercicio 9: Enum Moneda ---")
            Moneda.values().forEach { moneda ->
                appendLine("${moneda.name} -> Símbolo: ${moneda.simbolo}")
            }
        }.trimEnd()
    }

    fun ejecutarEjercicio10(): String {
        return buildString {
            appendLine("--- Ejercicio 10: Enum Nivel ---")
            appendLine("ALTO (${Nivel.ALTO.puntos}) > MEDIO (${Nivel.MEDIO.puntos}): ${Nivel.ALTO.esMayorQue(Nivel.MEDIO)}")
            appendLine("BAJO (${Nivel.BAJO.puntos}) > MEDIO (${Nivel.MEDIO.puntos}): ${Nivel.BAJO.esMayorQue(Nivel.MEDIO)}")
            append("MEDIO (${Nivel.MEDIO.puntos}) > BAJO (${Nivel.BAJO.puntos}): ${Nivel.MEDIO.esMayorQue(Nivel.BAJO)}")
        }
    }

    fun ejecutarTodos(numeroDia: Int = 3): String {
        return listOf(
            ejecutarEjercicio1(),
            ejecutarEjercicio2(),
            ejecutarEjercicio3(),
            ejecutarEjercicio4(),
            ejecutarEjercicio5(),
            ejecutarEjercicio6(),
            ejecutarEjercicio7(),
            ejecutarEjercicio8(numeroDia),
            ejecutarEjercicio9(),
            ejecutarEjercicio10()
        ).joinToString("\n\n")
    }
}

fun main() {
    println(EjerciciosRunner.ejecutarTodos(3))
}

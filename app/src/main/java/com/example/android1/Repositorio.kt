package com.example.android1

interface Repositorio<T> {
    fun agregar(item: T)
    fun obtener(id: Int): T
    fun eliminar(id: Int)
    fun tamano(): Int
}

class RepositorioMemoria<T> : Repositorio<T> {
    private val elementos = mutableListOf<T>()

    override fun agregar(item: T) {
        elementos.add(item)
    }

    override fun obtener(id: Int): T {
        return elementos[id]
    }

    override fun eliminar(id: Int) {
        if (id in elementos.indices) {
            elementos.removeAt(id)
        }
    }

    override fun tamano(): Int = elementos.size

    fun listarTodos(): List<T> = elementos.toList()
}

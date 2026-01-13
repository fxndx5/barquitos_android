package com.fga.barquitos

public class Barco(val fila: Int, val columna: Int)

class ContenedorBarcos {
    val barcos = mutableListOf<Barco>()

    fun agregarBarco(fila: Int, columna: Int) {
        barcos.add(Barco(fila, columna))
    }

    fun disparar(fila: Int, columna: Int): Boolean {
        val barco = barcos.find { it.fila == fila && it.columna == columna}
        if (barco != null) {
            barcos.remove(barco)
            return true
        }
        return false
    }

    fun todosHundidos(): Boolean = barcos.isEmpty()
}
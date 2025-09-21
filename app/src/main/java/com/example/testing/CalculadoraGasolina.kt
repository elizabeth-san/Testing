package com.example.testing

class CalculadoraGasolina {
    fun calcularTotal(precioLitro: Double, litros: Double, propina: Double = 0.0): Double {
        return precioLitro * litros + propina
    }
}
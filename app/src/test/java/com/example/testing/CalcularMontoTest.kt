package com.example.testing

import org.junit.Assert.assertEquals
import org.junit.Test

class CalculadoraGasolinaTest {

    @Test
    fun calcularTotal_sinPropina_esCorrecto() {
        val calculadora = CalculadoraGasolina()
        val resultado = calculadora.calcularTotal(22.35, 40.0)
        assertEquals(894.0, resultado, 0.001)
    }

    @Test
    fun calcularTotal_conPropina_esCorrecto() {
        val calculadora = CalculadoraGasolina()
        val resultado = calculadora.calcularTotal(22.35, 40.0, 10.0)
        assertEquals(904.0, resultado, 0.001)
    }
}
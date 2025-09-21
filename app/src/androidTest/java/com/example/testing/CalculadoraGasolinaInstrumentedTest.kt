package com.example.testing

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CalculadoraGasolinaInstrumentedTest {

    @Test
    fun usarAppContext_yCalcularTotal() {
        val appContext = InstrumentationRegistry.getInstrumentation().targetContext
        assertEquals("com.example.costogasolina", appContext.packageName)

        val calculadora = CalculadoraGasolina()
        val resultado = calculadora.calcularTotal(22.35, 40.0)
        assertEquals(894.0, resultado, 0.001)
    }
}

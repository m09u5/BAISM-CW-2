package com.example.tesrt

import org.junit.Assert.assertEquals
import org.junit.Test

class CalculatorTest {

    @Test
    fun addition_isCorrect() {
        assertEquals(4, 2 + 2)
    }

    @Test
    fun subtraction_isCorrect() {
        val calculator = Calculator()
        assertEquals(3, calculator.subtract(5, 2))
    }
}
package com.example.tesrt

import org.junit.Assert.assertEquals
import org.junit.Test

class CalculatorTest {

    @Test
    fun addition_isCorrect() {
        val calculator = Calculator()
        assertEquals(4, calculator.add(2, 2))
    }

    @Test
    fun subtraction_isCorrect() {
        val calculator = Calculator()
        assertEquals(3, calculator.subtract(5, 2))
    }
}
package com.company;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorSimpleTest {

    @Test
    void whenAddTwoIntegersThenReturnSum() {
        var expected = 5;
        var actual = Calculator.add(2, 3);

        assertEquals(expected, actual);
    }

    @Test
    void whenDivideTwoIntegersThenReturnDouble() {
        var expected = 1.3D;
        var actual = Calculator.divide(4, 3);

        assertEquals(expected, actual, 0.1);
    }

    @Test
    void whenDivideToZeroThenThrowException() {
        var exception = assertThrows(
                ArithmeticException.class,
                () -> Calculator.divide(5, 0));

        assertEquals("Cannot divide by zero", exception.getMessage());
    }

}
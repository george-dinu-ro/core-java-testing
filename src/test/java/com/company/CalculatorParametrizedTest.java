package com.company;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class CalculatorParametrizedTest {

    @ParameterizedTest
    @MethodSource("validAdditionCases")
    void whenAddTwoIntegersThenReturnExpected(int a, int b, int expected) {
        var actual = Calculator.add(a, b);
        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @MethodSource("invalidAdditionCases")
    void whenAddTwoIntegersThenNotReturnExpected(int a, int b, int expected) {
        var actual = Calculator.add(a, b);
        assertNotEquals(expected, actual);
    }

    private static Stream<Arguments> validAdditionCases() {
        return Stream.of(
                Arguments.of(0, 0, 0),
                Arguments.of(1, 2, 3),
                Arguments.of(10, 20, 30),
                Arguments.of(0, 10, 10),
                Arguments.of(10, 0, 10),
                Arguments.of(10, -20, -10),
                Arguments.of(-10, -20, -30));
    }

    private static Stream<Arguments> invalidAdditionCases() {
        return Stream.of(
                Arguments.of(0, 0, 1),
                Arguments.of(1, 2, 4),
                Arguments.of(10, 20, 40),
                Arguments.of(0, 10, 20),
                Arguments.of(10, 0, 20),
                Arguments.of(10, -20, -20),
                Arguments.of(-10, -20, -40));
    }

}
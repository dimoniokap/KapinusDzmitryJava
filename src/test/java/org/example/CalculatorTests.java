package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorTests {

    @Test
    @DisplayName("Проверка сложения")
    void checkAdditionTest() {
        assertEquals(8, Calculator.addition(5, 3),
                "Результат сложения не соответствует ожидаемому");
    }

    @Test
    @DisplayName("Проверка вычитания")
    void checkMinusTest() {
        assertEquals(2, Calculator.minus(3, 5),
                "Результат вычитания не соответствует ожидаемому");
    }

    @Test
    @DisplayName("Проверка умножения")
    void checkMultiplicationTest() {
        assertEquals(15, Calculator.multiplication(5, 3),
                "Результат умножения не соответствует ожидаемому");
    }

    @Test
    @DisplayName("Проверка деления")
    void checkDivisionTest() {
        assertEquals(2, Calculator.division(6, 3),
                "Результат деления не соответствует ожидаемому");
    }

    @Test
    @DisplayName("Проверка деления на ноль")
    void checkDivisionByZeroTest() {
        assertThrows("При делении на ноль должно выбрасываться IllegalArgumentException",
                IllegalArgumentException.class, () -> Calculator.division(10, 0)
        );
    }
}


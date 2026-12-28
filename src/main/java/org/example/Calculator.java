package org.example;

public class Calculator {

    static public double addition(double number1, double number2) {
        return number1 + number2;
    }

    static public double minus(double number1, double number2) {
        return number2 - number1;
    }

    static public double multiplication(double number1, double number2) {
        return number1 * number2;
    }

    static public double division(double number1, double number2) {
        if (number2 == 0) {
            throw new IllegalArgumentException("Деление на ноль невозможно");
        }
        return number1 / number2;
    }
}
package org.example;


import java.util.Random;

public class Main {

    public static void main(String[] args) {
        Random random = new Random();

        int number1 = random.nextInt(1000);
        int number2 = random.nextInt(1000);

        double sumResult = Calculator.addition(number1, number2);
        double minusResult = Calculator.minus(number1, number2);
        double multiplicationResult = Calculator.multiplication(number1, number2);
        double divisionResult = Calculator.division(number1, number2);

        System.out.printf("Результат сложения %s и %s: %s%n", number1, number2, sumResult);
        System.out.printf("Результат вычитания %s от %s: %s%n", number2, number1, minusResult);
        System.out.printf("Результат умножения %s на %s: %s%n", number1, number2, multiplicationResult);
        System.out.printf("Результат деления %s на %s: %s%n", number1, number2, divisionResult);
    }
}

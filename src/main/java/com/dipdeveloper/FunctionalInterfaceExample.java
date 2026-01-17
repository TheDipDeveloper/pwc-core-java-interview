package com.dipdeveloper;

/**
 * A functional interface has exactly ONE abstract method.
 * It enables lambda expressions.
 *
 * IT Project Use Case:
 * Used in Streams, async processing, and callbacks.
 */

@FunctionalInterface
interface Calculator {
    int add(int a, int b);
}

public class FunctionalInterfaceExample {

    public static void main(String[] args) {

        Calculator calculator = (a, b) -> a + b;
        System.out.println(calculator.add(10, 20));
    }
}


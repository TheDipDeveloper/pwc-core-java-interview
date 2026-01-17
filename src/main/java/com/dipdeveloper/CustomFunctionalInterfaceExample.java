package com.dipdeveloper;

/**
 * Custom functional interfaces are created
 * when built-in ones don't match business needs.
 */

@FunctionalInterface
interface Greeting {
    void greet(String name);
}

public class CustomFunctionalInterfaceExample {

    public static void main(String[] args) {

        Greeting greeting = name -> System.out.println("Hello " + name);
        greeting.greet("PwC");
    }
}


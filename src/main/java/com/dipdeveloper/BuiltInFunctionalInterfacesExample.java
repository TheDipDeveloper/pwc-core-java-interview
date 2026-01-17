package com.dipdeveloper;

/**
 * Common built-in functional interfaces:
 * Predicate, Function, Consumer, Supplier
 *
 * IT Project Use Case:
 * Used for validation, transformation, and logging.
 */

import java.util.function.Predicate;

public class BuiltInFunctionalInterfacesExample {

    public static void main(String[] args) {

        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println(isEven.test(14));
    }
}


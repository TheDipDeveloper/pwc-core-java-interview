package com.dipdeveloper;

/**
 * Java 8 introduced functional programming into Java.
 *
 * Key features:
 * 1. Lambda Expressions
 * 2. Functional Interfaces
 * 3. Stream API
 * 4. Default methods
 *
 * IT Project Use Case:
 * Used heavily in microservices for data processing,
 * filtering responses, and improving code readability.
 */

import java.util.*;

public class Java8FeaturesExample {

    public static void main(String[] args) {

        // Lambda + Stream example
        List<String> technologies = Arrays.asList("Java", "Spring", "Java");

        technologies.stream()
                .distinct()
                .forEach(System.out::println);
    }
}


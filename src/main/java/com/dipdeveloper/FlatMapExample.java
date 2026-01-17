package com.dipdeveloper;

/**
 * flatMap is used to flatten nested collections.
 *
 * IT Project Use Case:
 * Used when objects contain nested lists.
 */

import java.util.*;

class EmployeeCity {
    List<String> cities;

    EmployeeCity(List<String> cities) {
        this.cities = cities;
    }
}

public class FlatMapExample {

    public static void main(String[] args) {

        List<EmployeeCity> employees = Arrays.asList(
                new EmployeeCity(Arrays.asList("Delhi", "Mumbai")),
                new EmployeeCity(Arrays.asList("Mumbai", "Bangalore"))
        );

        employees.stream()
                .flatMap(emp -> emp.cities.stream())
                .distinct()
                .forEach(System.out::println);
    }
}


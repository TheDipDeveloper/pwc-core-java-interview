package com.dipdeveloper;

/**
 * Stream API helps in filtering and transforming collections.
 *
 * IT Project Use Case:
 * Used in reports and analytics dashboards.
 */

import java.util.*;

class Employee {
    String name;
    String department;

    Employee(String name, String department) {
        this.name = name;
        this.department = department;
    }
}

public class DistinctDepartmentExample {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee("Amit", "IT"),
                new Employee("Subhadip", "HR"),
                new Employee("Sneha", "IT")
        );

        employees.stream()
                .map(emp -> emp.department)
                .distinct()
                .forEach(System.out::println);
    }
}


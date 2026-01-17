package com.dipdeveloper;

/**
 * Immutable objects cannot be modified after creation.
 *
 * IT Project Use Case:
 * Used for thread safety and caching.
 */

final class ImmutableEmployee {

    private final String name;

    ImmutableEmployee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

public class ImmutableObjectExample {

    public static void main(String[] args) {

        ImmutableEmployee emp = new ImmutableEmployee("Subhadip");
        System.out.println(emp.getName());
    }
}


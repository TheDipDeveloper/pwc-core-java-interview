package com.dipdeveloper;

/**
 * CopyOnWriteArrayList is thread-safe and fail-safe.
 *
 * IT Project Use Case:
 * Used in read-heavy concurrent applications.
 */

import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteArrayListExample {

    public static void main(String[] args) {

        CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
        list.add("Java");
        list.add("Spring");

        System.out.println(list);
    }
}


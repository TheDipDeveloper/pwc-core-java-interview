package com.dipdeveloper;

/**
 * HashMap uses hashCode() and equals() to store and retrieve data.
 *
 * IT Project Use Case:
 * Used everywhere - caching, lookup tables, configs.
 */

import java.util.*;

public class HashMapInternalExample {

    public static void main(String[] args) {

        Map<String, Integer> map = new HashMap<>();
        map.put("Java", 8);

        System.out.println(map.get("Java"));
    }
}


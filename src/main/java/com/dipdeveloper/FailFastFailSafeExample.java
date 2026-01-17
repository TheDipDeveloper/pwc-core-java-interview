package com.dipdeveloper;

/**
 * Fail-fast iterators throw ConcurrentModificationException.
 * Fail-safe iterators work on copied data.
 *
 * IT Project Use Case:
 * Important in concurrent systems.
 */

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class FailFastFailSafeExample {

    public static void main(String[] args) {

        List<String> list = new ArrayList<>();
        list.add("Java");

        // Fail-fast
        Iterator<String> iterator = list.iterator();

        List<String> safeList = new CopyOnWriteArrayList<>();
        safeList.add("Spring");

        // Fail-safe
        for (String s : safeList) {
            safeList.add("Boot");
        }

        System.out.println(safeList);
    }
}


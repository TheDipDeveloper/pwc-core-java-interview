package com.dipdeveloper;

/**
 * Best approach: ExecutorService
 *
 * IT Project Use Case:
 * Used in async processing and background jobs.
 */

import java.util.concurrent.*;

public class ThreadCreationExample {

    public static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        executor.submit(() -> System.out.println("Thread executed"));
        executor.shutdown();
    }
}


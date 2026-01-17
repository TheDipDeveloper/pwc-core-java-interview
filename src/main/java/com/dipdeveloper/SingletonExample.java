package com.dipdeveloper;

/**
 * Explanation:
 * Singleton Design Pattern ensures that only ONE instance of a class
 * is created and that instance is globally accessible.
 *
 * Why Singleton is used in IT projects:
 * - Logging framework (LogManager)
 * - Application configuration manager
 * - Database connection pool
 * - Cache manager
 * - Thread pool manager
 *
 * In enterprise applications, creating multiple instances of these
 * classes can lead to:
 * - Memory wastage
 * - Inconsistent application state
 * - Performance issues
 *
 * This implementation uses:
 * Initialization-on-Demand Holder Idiom
 * - Thread-safe
 * - Lazy loaded
 * - No synchronization overhead
 */

public class SingletonExample {

    // Private constructor to prevent object creation from outside
    private SingletonExample() {
        System.out.println("Singleton instance created");
    }

    /**
     * Static inner helper class
     * Loaded only when getInstance() is called
     */
    private static class SingletonHelper {
        private static final SingletonExample INSTANCE = new SingletonExample();
    }

    // Global access point for Singleton instance
    public static SingletonExample getInstance() {
        return SingletonHelper.INSTANCE;
    }

    // Sample business method (example: logging)
    public void log(String message) {
        System.out.println("LOG :: " + message);
    }

    /**
     * Main method to test Singleton behavior
     */
    public static void main(String[] args) {

        // Get Singleton instances
        SingletonExample instance1 = SingletonExample.getInstance();
        SingletonExample instance2 = SingletonExample.getInstance();

        // Calling business method
        instance1.log("Application started");
        instance2.log("Processing user request");

        // Verify only one instance is created
        System.out.println("Both references point to same object: " + (instance1 == instance2));
    }
}


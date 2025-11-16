

/*
 * Course: CS451
 * Student: Ashmit Nirwan
 * Program: Multithreading Example using two methods
 * -----------------------------------------------
 * This program demonstrates how to create and run threads in Java using:
 *   1. Extending the Thread class
 *   2. Implementing the Runnable interface
 *
 * Each method creates three threads:
 *   - The first prints the letter 'a' 100 times
 *   - The second prints the letter 'b' 100 times
 *   - The third prints the integers 1 through 100
 *
 * The program also displays when each thread starts and finishes execution.
 */

// ==========================
// Method 1: Extending Thread
// ==========================

// Thread that prints the letter 'a' 100 times
class ThreadA extends Thread {
    public void run() {
        System.out.println("ThreadA started...");
        for (int i = 0; i < 100; i++) {
            System.out.print("a ");
        }
        System.out.println("\nThreadA finished.");
    }
}

// Thread that prints the letter 'b' 100 times
class ThreadB extends Thread {
    public void run() {
        System.out.println("ThreadB started...");
        for (int i = 0; i < 100; i++) {
            System.out.print("b ");
        }
        System.out.println("\nThreadB finished.");
    }
}

// Thread that prints the numbers 1 through 100
class ThreadNumbers extends Thread {
    public void run() {
        System.out.println("ThreadNumbers started...");
        for (int i = 1; i <= 100; i++) {
            System.out.print(i + " ");
        }
        System.out.println("\nThreadNumbers finished.");
    }
}

public class ThreadExample1 {
    public static void main(String[] args) {
        System.out.println("=== Example 1: Using 'extends Thread' ===");

        // Create thread objects
        ThreadA t1 = new ThreadA();
        ThreadB t2 = new ThreadB();
        ThreadNumbers t3 = new ThreadNumbers();

        // Start all threads
        t1.start();
        t2.start();
        t3.start();

        // Wait for all threads to complete before ending main thread
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }

        System.out.println("All threads finished (extends Thread example).");
        System.out.println("==============================================\n");
    }
}

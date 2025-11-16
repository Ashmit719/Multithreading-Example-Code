
/*
 * Course: CS451
 * Student: Ashmit Nirwan
 * Program: Multithreading Example using Runnable Interface
 * -------------------------------------------------------
 * This part of the program uses the Runnable interface instead of extending Thread.
 * It demonstrates that Runnable allows a class to extend another superclass if needed.
 */

// =======================================
// Method 2: Implementing Runnable Interface
// =======================================

// Runnable that prints the letter 'a' 100 times
class PrintA implements Runnable {
    public void run() {
        System.out.println("PrintA thread started...");
        for (int i = 0; i < 100; i++) {
            System.out.print("a ");
        }
        System.out.println("\nPrintA thread finished.");
    }
}

// Runnable that prints the letter 'b' 100 times
class PrintB implements Runnable {
    public void run() {
        System.out.println("PrintB thread started...");
        for (int i = 0; i < 100; i++) {
            System.out.print("b ");
        }
        System.out.println("\nPrintB thread finished.");
    }
}

// Runnable that prints the numbers 1 through 100
class PrintNumbers implements Runnable {
    public void run() {
        System.out.println("PrintNumbers thread started...");
        for (int i = 1; i <= 100; i++) {
            System.out.print(i + " ");
        }
        System.out.println("\nPrintNumbers thread finished.");
    }
}

public class ThreadExample2 {
    public static void main(String[] args) {
        System.out.println("=== Example 2: Using 'implements Runnable' ===");

        // Create Thread objects and pass Runnable instances
        Thread t1 = new Thread(new PrintA());
        Thread t2 = new Thread(new PrintB());
        Thread t3 = new Thread(new PrintNumbers());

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

        System.out.println("All threads finished (implements Runnable example).");
        System.out.println("===============================================");
    }
}

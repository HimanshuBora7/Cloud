package ngla;

import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/**
 * A simpler, self-contained example of using a Semaphore.
 * All logic is within the main method for clarity.
 */
public class semaphoreDemo {

    public static void main(String[] args) {
        System.out.println("--- Simple Semaphore Demonstration ---");

        // 1. Create a Semaphore with 2 permits.
        // This means only 2 threads can access the "resource" at the same time.
        Semaphore resourceLimiter = new Semaphore(2);

        System.out.println("Resource pool has 2 available slots.");

        // 2. Create 5 worker threads. They will all try to access the resource.
        for (int i = 1; i <= 5; i++) {
            final int workerId = i;

            // Create a new thread using a lambda expression for the task.
            Thread worker = new Thread(() -> {
                try {
                    System.out.println("Worker #" + workerId + " is waiting to access the resource.");

                    // a. Acquire a permit. The thread will wait here if all permits are taken.
                    resourceLimiter.acquire();

                    System.out.println("-> Worker #" + workerId + " has acquired a slot and is working.");

                    // b. Simulate work by sleeping for a few seconds.
                    TimeUnit.SECONDS.sleep(3);

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("Worker #" + workerId + " was interrupted.");
                } finally {
                    System.out.println("<- Worker #" + workerId + " is releasing its slot.");

                    // c. Release the permit, making it available for another waiting thread.
                    // This is in a 'finally' block to ensure it always runs.
                    resourceLimiter.release();
                }
            });

            worker.start();
        }
    }
}

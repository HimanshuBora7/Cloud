package ngla;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

/**
 * A simpler, self-contained example of the Producer-Consumer problem.
 * All logic is within the main method for clarity.
 */
public class producer_consumer {

    public static void main(String[] args) {
        System.out.println("--- Simple Producer-Consumer Demonstration ---");

        // 1. Create the shared resource (the "counter" or queue).
        // It has a fixed capacity of 4 items.
        BlockingQueue<Integer> sharedQueue = new ArrayBlockingQueue<>(4);

        // 2. Create the Producer thread.
        // Its job is to produce items and add them to the queue.
        Thread producerThread = new Thread(() -> {
            try {
                for (int i = 0; i < 10; i++) {
                    System.out.println("Producing: " + i);
                    // put() will wait if the queue is full.
                    sharedQueue.put(i);
                    Thread.sleep(100); // Simulate work
                }
                System.out.println("Producer finished.");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // 3. Create the Consumer thread.
        // Its job is to take items from the queue and consume them.
        Thread consumerThread = new Thread(() -> {
            try {
                int itemsConsumed = 0;
                while (itemsConsumed < 10) {
                    // take() will wait if the queue is empty.
                    Integer value = sharedQueue.take();
                    System.out.println("Consuming: " + value);
                    itemsConsumed++;
                    Thread.sleep(250); // Simulate work
                }
                System.out.println("Consumer finished.");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // 4. Start both threads to run concurrently.
        producerThread.start();
        consumerThread.start();
    }
}


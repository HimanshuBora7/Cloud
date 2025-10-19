package ngla;

/**
 * A simple demonstration of creating a Thread using the Runnable interface.
 */
public class thread_runnable {

    public static void main(String[] args) {
        System.out.println("Main thread is starting.");

        // 1. Create a task (a Runnable object) for the new thread.
        // We are using a lambda expression for conciseness, which is a modern
        // way to implement a functional interface like Runnable.
        Runnable task = () -> {
            // This is the code that will run in the new thread.
            System.out.println("-> New thread is running...");
            try {
                // Simulate some work by pausing for 2 seconds.
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.err.println("Thread was interrupted.");
            }
            System.out.println("-> New thread has finished.");
        };

        // 2. Create a new Thread object and pass the Runnable task to its constructor.
        // The Thread class knows how to execute the code inside the task's run() method.
        Thread workerThread = new Thread(task);

        // 3. Start the new thread.
        // This tells the Java Virtual Machine to schedule the thread for execution.
        // It will call the run() method of our task in a separate thread of execution.
        workerThread.start();

        System.out.println("Main thread continues to run while the worker thread executes.");
        System.out.println("Main thread has finished.");
    }
}

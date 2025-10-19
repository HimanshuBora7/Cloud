package ngla;
/**
 * A simple program to demonstrate the different states of a thread's lifecycle.
 * This version only prints the state of the thread.
 */
public class running_state implements Runnable {

    /**
     * The run() method contains the code that will be executed by the new thread.
     */
    @Override
    public void run() {
        try {
            // The thread will be in the TIMED_WAITING state while sleeping.
            Thread.sleep(2000); // Pauses for 2 seconds
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Runnable task = new running_state();
        Thread workerThread = new Thread(task);

        // State 1: NEW
        System.out.println(workerThread.getState());

        // State 2: RUNNABLE
        workerThread.start();
        System.out.println(workerThread.getState());

        // Give the worker thread a moment to start sleeping
        Thread.sleep(500);

        // State 3: TIMED_WAITING
        System.out.println(workerThread.getState());

        // Wait for the worker thread to finish completely.
        workerThread.join();

        // State 4: TERMINATED
        System.out.println(workerThread.getState());
    }
}



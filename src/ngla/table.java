package ngla;

/**
 * A simple class that defines a task for printing a multiplication table.
 * This class implements the Runnable interface, so its instances can be
 * executed by a Thread.
 */
class TablePrinter implements Runnable {
    private final int number;

    /**
     * Constructor to specify which multiplication table to print.
     * @param number The number for the multiplication table (e.g., 2 or 3).
     */
    public TablePrinter(int number) {
        this.number = number;
    }

    /**
     * This is the entry point for the thread. The code inside this method
     * will be executed when the thread starts.
     */
    @Override
    public void run() {
        // Set the name of the thread for clearer output
        Thread.currentThread().setName("TableOf" + number + "Thread");

        System.out.println(Thread.currentThread().getName() + " has started.");

        // Loop from 1 to 10 to print the table.
        for (int i = 1; i <= 10; i++) {
            System.out.println(Thread.currentThread().getName() + ": " + number + " * " + i + " = " + (number * i));
            try {
                // Pause for a short moment to make thread interleaving more obvious.
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.err.println(Thread.currentThread().getName() + " was interrupted.");
                // Restore the interrupted status
                Thread.currentThread().interrupt();
            }
        }

        System.out.println(Thread.currentThread().getName() + " has finished.");
    }
}

/**
 * The main class to demonstrate printing tables using multiple threads.
 */
public class table {

    public static void main(String[] args) {
        System.out.println("Main thread is starting.");

        // 1. Create two separate tasks, one for the table of 2 and one for the table of 3.
        Runnable taskForTableOf2 = new TablePrinter(2);
        Runnable taskForTableOf3 = new TablePrinter(3);

        // 2. Create a new Thread for each task.
        Thread thread1 = new Thread(taskForTableOf2);
        Thread thread2 = new Thread(taskForTableOf3);

        // 3. Start both threads. This will cause their run() methods to be executed concurrently.
        thread1.start();
        thread2.start();

        System.out.println("Main thread has started the two table-printing threads.");
    }
}


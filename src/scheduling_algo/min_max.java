package scheduling_algo;

import java.util.Arrays;

/**
 * A class to demonstrate a simplified Min-Max scheduling algorithm for assigning tasks to virtual machines.
 * The goal of the Min-Max algorithm is to minimize the overall completion time (makespan) by
 * assigning tasks with the longest minimum execution time first.
 */
public class min_max {

    // Represents the execution time for each task on each machine.
    // The value at taskExecutionTimes[i][j] is the time taken by task 'i' on machine 'j'.
    private final int[][] taskExecutionTimes;

    // The number of tasks to be scheduled.
    private final int numTasks;

    // The number of available machines (VMs).
    private final int numMachines;

    /**
     * Constructor to initialize the scheduler with tasks and machines data.
     *
     * @param taskExecutionTimes A 2D array where rows represent tasks and columns represent machines.
     */
    public min_max(int[][] taskExecutionTimes) {
        if (taskExecutionTimes == null || taskExecutionTimes.length == 0) {
            throw new IllegalArgumentException("Task execution times cannot be null or empty.");
        }
        this.taskExecutionTimes = taskExecutionTimes;
        this.numTasks = taskExecutionTimes.length;
        this.numMachines = taskExecutionTimes[0].length;
    }

    /**
     * Executes the Min-Max scheduling algorithm.
     *
     * The algorithm works as follows:
     * 1. For each task, find the machine that can complete it in the minimum amount of time.
     * 2. Among all tasks, find the one with the maximum of these minimum completion times.
     * 3. Assign that task to its corresponding best machine.
     * 4. Update the ready time for that machine.
     * 5. Repeat the process until all tasks are scheduled.
     */
    public void schedule() {
        // Keeps track of the time when each machine will be free. Initially all are free at time 0.
        int[] machineReadyTimes = new int[numMachines];
        // Keeps track of which tasks have been scheduled.
        boolean[] isTaskScheduled = new boolean[numTasks];

        // Stores the final schedule: task -> machine and completion time.
        int[] taskToMachineMap = new int[numTasks];
        int[] taskCompletionTimes = new int[numTasks];

        System.out.println("Starting Min-Max Scheduling Process...\n");

        // The main loop runs once for each task to be scheduled.
        for (int scheduledCount = 0; scheduledCount < numTasks; scheduledCount++) {

            long maxOfMinCompletionTime = -1;
            int taskToSchedule = -1;
            int machineToAssign = -1;

            // Find the best task to schedule in this round.
            for (int task = 0; task < numTasks; task++) {
                // Skip tasks that are already scheduled.
                if (isTaskScheduled[task]) {
                    continue;
                }

                long minCompletionTimeForTask = Long.MAX_VALUE;
                int bestMachineForTask = -1;

                // Find the best machine for the current task (the one with the minimum completion time).
                for (int machine = 0; machine < numMachines; machine++) {
                    int executionTime = taskExecutionTimes[task][machine];
                    int completionTime = machineReadyTimes[machine] + executionTime;

                    if (completionTime < minCompletionTimeForTask) {
                        minCompletionTimeForTask = completionTime;
                        bestMachineForTask = machine;
                    }
                }

                // If this task's minimum completion time is the largest we've seen so far, select it for scheduling.
                if (minCompletionTimeForTask > maxOfMinCompletionTime) {
                    maxOfMinCompletionTime = minCompletionTimeForTask;
                    taskToSchedule = task;
                    machineToAssign = bestMachineForTask;
                }
            }

            // Schedule the selected task and update the machine's ready time.
            machineReadyTimes[machineToAssign] = (int) maxOfMinCompletionTime;
            taskToMachineMap[taskToSchedule] = machineToAssign;
            taskCompletionTimes[taskToSchedule] = (int) maxOfMinCompletionTime;
            isTaskScheduled[taskToSchedule] = true;

            System.out.printf("Round %d: Scheduling Task %d on Machine %d. Completion Time: %d\n",
                    (scheduledCount + 1), taskToSchedule, machineToAssign, (int) maxOfMinCompletionTime);
        }

        System.out.println("\n--- Scheduling Complete ---");
        printResults(taskToMachineMap, taskCompletionTimes, machineReadyTimes);
    }

    /**
     * Prints the final scheduling results.
     *
     * @param taskToMachineMap The array mapping each task to a machine.
     * @param taskCompletionTimes The array storing the completion time of each task.
     * @param machineReadyTimes The final ready times of all machines.
     */
    private void printResults(int[] taskToMachineMap, int[] taskCompletionTimes, int[] machineReadyTimes) {
        System.out.println("\nFinal Schedule:");
        for (int i = 0; i < numTasks; i++) {
            System.out.printf("  - Task %d assigned to Machine %d, completes at time %d\n",
                    i, taskToMachineMap[i], taskCompletionTimes[i]);
        }

        // The makespan is the maximum of all machine ready times, which is the overall completion time.
        int makespan = Arrays.stream(machineReadyTimes).max().orElse(0);
        System.out.println("\n----------------------------------");
        System.out.println("Makespan (Overall Completion Time): " + makespan);
        System.out.println("----------------------------------");
    }


    /**
     * Main method to run an example of the Min-Max scheduler.
     */
    public static void main(String[] args) {
        // Example input: 4 tasks and 2 machines.
        // Values represent the time units each task takes on each machine.
        // For example, Task 0 takes 140 time units on Machine 0 and 100 on Machine 1.
        int[][] taskExecutionTimes = {
                // Machine 0, Machine 1
                {140, 100}, // Task 0
                {20, 100},  // Task 1
                {60, 80},   // Task 2

        };

        min_max scheduler = new min_max(taskExecutionTimes);
        scheduler.schedule();
    }
}

import java.util.*;

class Job {
    char id;        // Job ID (A, B, C, etc.)
    int deadline;   // Deadline of job
    int profit;     // Profit if job is completed before or on deadline

    public Job(char id, int deadline, int profit) {
        this.id = id;
        this.deadline = deadline;
        this.profit = profit;
    }
}

public class JobSequencing {

    // Function to find the maximum profit sequence of jobs
    public static void jobSequencing(Job[] jobs) {
        int n = jobs.length;

        // Step 1: Sort jobs by profit in descending order
        Arrays.sort(jobs, (a, b) -> b.profit - a.profit);

        // Step 2: Find maximum deadline to create a time slot array
        int maxDeadline = 0;
        for (Job job : jobs)
            maxDeadline = Math.max(maxDeadline, job.deadline);

        // Step 3: Create slot array to store result
        char[] result = new char[maxDeadline + 1]; // index 0 unused
        boolean[] slot = new boolean[maxDeadline + 1]; // keeps track of filled slots
        Arrays.fill(slot, false);

        int totalProfit = 0;

        // Step 4: Schedule jobs
        for (Job job : jobs) {
            // Find a free slot for this job (from its deadline backward)
            for (int j = job.deadline; j > 0; j--) {
                if (!slot[j]) {
                    slot[j] = true;
                    result[j] = job.id;
                    totalProfit += job.profit;
                    break;
                }
            }
        }

        // Step 5: Display results
        System.out.print("Job sequence: ");
        for (int i = 1; i <= maxDeadline; i++) {
            if (slot[i]) System.out.print(result[i] + " ");
        }
        System.out.println("\nTotal Profit: " + totalProfit);
    }

    // === Main Method ===
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of jobs: ");
        int n = sc.nextInt();
        Job[] jobs = new Job[n];

        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter Job ID (char): ");
            char id = sc.next().charAt(0);
            System.out.print("Enter Deadline: ");
            int deadline = sc.nextInt();
            System.out.print("Enter Profit: ");
            int profit = sc.nextInt();

            jobs[i] = new Job(id, deadline, profit);
        }

        System.out.println("\n=== Job Sequencing using Greedy Method ===");
        jobSequencing(jobs);

        sc.close();
    }
}

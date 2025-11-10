import java.util.*;

public class Job2 {
    
    // Structure to hold each job
    static class Job {
        int id;        
        int deadline;  
        int profit;    
        Job(int id, int deadline, int profit) {
            this.id = id;
            this.deadline = deadline;
            this.profit = profit;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Take input
        System.out.print("Enter number of jobs: ");
        int n = sc.nextInt();

        Job[] jobs = new Job[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter deadline and profit for job " + (i + 1) + ": ");
            int d = sc.nextInt();
            int p = sc.nextInt();
            jobs[i] = new Job(i + 1, d, p);
        }

        // Step 2: Sort jobs by descending profit (Greedy)
        Arrays.sort(jobs, (a, b) -> b.profit - a.profit);

        // Step 3: Find maximum deadline
        int maxDeadline = 0;
        for (Job job : jobs) {
            if (job.deadline > maxDeadline)
                maxDeadline = job.deadline;
        }

        // Step 4: Create time slots
        int[] slot = new int[maxDeadline + 1]; // index 1..maxDeadline
        Arrays.fill(slot, -1);

        int totalProfit = 0;

        // Step 5: Schedule jobs
        for (Job job : jobs) {
            // Try to schedule this job at the latest available slot before its deadline
            for (int t = job.deadline; t > 0; t--) {
                if (slot[t] == -1) {  // free slot found
                    slot[t] = job.id;
                    totalProfit += job.profit;
                    break;
                }
            }
        }

        // Step 6: Display results
        System.out.println("\nScheduled Jobs (in time order):");
        for (int i = 1; i <= maxDeadline; i++) {
            if (slot[i] != -1)
                System.out.print("Job" + slot[i] + " ");
        }

        System.out.println("\nTotal Profit = " + totalProfit);
    }
}

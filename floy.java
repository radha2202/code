import java.util.*;

public class floy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Take number of offices (nodes)
        System.out.print("Enter number of offices: ");
        int n = sc.nextInt();

        int[][] cost = new int[n][n];

        // Step 2: Take input cost matrix
        System.out.println("Enter the cost matrix (use 999 for no direct connection):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                cost[i][j] = sc.nextInt();
            }
        }

        // Step 3: Apply Floyd–Warshall Algorithm
        for (int k = 0; k < n; k++) {          
            for (int i = 0; i < n; i++) {     
                for (int j = 0; j < n; j++) {  
                    if (cost[i][j] > cost[i][k] + cost[k][j]) {
                        cost[i][j] = cost[i][k] + cost[k][j];
                    }
                }
            }
        }

        // Step 4: Print the result
        System.out.println("\nMinimum cost between every pair of offices:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (cost[i][j] == 999)
                    System.out.print("INF ");  // INF means no connection
                else
                    System.out.print(cost[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}

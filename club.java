import java.util.*;
public class club {

    static class Node {
        int level;              
        int costSoFar;          
        int bound;              
        boolean[] usedCol;      
        int[] assign;           

        Node(int n) {
            usedCol = new boolean[n];
            assign = new int[n];
            Arrays.fill(assign, -1);
        }
    }

    static int lowerBound(int[][] cost, Node node) {
        int n = cost.length;
        int lb = node.costSoFar;
        for (int r = node.level; r < n; r++) {
            int min = Integer.MAX_VALUE;
            for (int c = 0; c < n; c++) {
                if (!node.usedCol[c] && cost[r][c] < min) min = cost[r][c];
            }

            if (min == Integer.MAX_VALUE) return Integer.MAX_VALUE / 4;
            lb += min;
        }
        return lb;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter N (students = clubs): ");
        int N = sc.nextInt();
        int[][] cost = new int[N][N];
        System.out.println("Enter the " + N + "x" + N + " cost matrix (row = student, col = club):");
        for (int i = 0; i < N; i++)
            for (int j = 0; j < N; j++)
                cost[i][j] = sc.nextInt();


        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.bound));

        Node root = new Node(N);
        root.level = 0;
        root.costSoFar = 0;
        root.bound = lowerBound(cost, root);
        pq.add(root);

        int bestCost = Integer.MAX_VALUE;
        int[] bestAssign = null;

        while (!pq.isEmpty()) {
            Node cur = pq.poll();


            if (cur.bound >= bestCost) continue;


            if (cur.level == N) {
                if (cur.costSoFar < bestCost) {
                    bestCost = cur.costSoFar;
                    bestAssign = cur.assign.clone();
                }
                continue;
            }

            int r = cur.level; 
            for (int c = 0; c < N; c++) {
                if (cur.usedCol[c]) continue;

                Node child = new Node(N);

                child.level = r + 1;
                child.costSoFar = cur.costSoFar + cost[r][c];
                System.arraycopy(cur.usedCol, 0, child.usedCol, 0, N);
                child.usedCol[c] = true;
                System.arraycopy(cur.assign, 0, child.assign, 0, N);
                child.assign[r] = c;


                child.bound = lowerBound(cost, child);
                if (child.bound < bestCost) pq.add(child);
            }
        }

        if (bestAssign == null) {
            System.out.println("No valid assignment found.");
        } else {
            System.out.println("\nMinimum Total Cost = " + bestCost);
            System.out.println("Assignment (student -> club):");
            for (int i = 0; i < N; i++) {
                System.out.println("Student " + (i + 1) + " -> Club " + (bestAssign[i] + 1));
            }
        }
    }
}

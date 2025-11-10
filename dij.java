import java.util.*;

public class dij{
    static class Edge {
        int to, weight;
        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    static class Node implements Comparable<Node> {
        int vertex, distance;
        Node(int vertex, int distance) {
            this.vertex = vertex;
            this.distance = distance;
        }
        public int compareTo(Node other) {
            return this.distance - other.distance;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Take number of nodes and edges
        System.out.print("Enter number of nodes (N): ");
        int N = sc.nextInt();
        System.out.print("Enter number of edges (M): ");
        int M = sc.nextInt();

        // Step 2: Create adjacency list
        List<List<Edge>> graph = new ArrayList<>();
        for (int i = 0; i <= N; i++) {
            graph.add(new ArrayList<>());
        }

        // Step 3: Take edge inputs
        System.out.println("Enter each edge (u v w):");
        for (int i = 0; i < M; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            int w = sc.nextInt();
            graph.get(u).add(new Edge(v, w)); // Directed edge
        }

        // Step 4: Take source node
        System.out.print("Enter starting node (K): ");
        int K = sc.nextInt();

        // Step 5: Dijkstra’s algorithm
        final int INF = 1000000000;
        int[] dist = new int[N + 1];
        Arrays.fill(dist, INF);
        dist[K] = 0;

        PriorityQueue<Node> pq = new PriorityQueue<>();
        pq.add(new Node(K, 0));

        while (!pq.isEmpty()) {
            Node curr = pq.poll();
            int u = curr.vertex;
            int d = curr.distance;

            if (d > dist[u]) continue;

            for (Edge e : graph.get(u)) {
                if (dist[e.to] > dist[u] + e.weight) {
                    dist[e.to] = dist[u] + e.weight;
                    pq.add(new Node(e.to, dist[e.to]));
                }
            }
        }

        // Step 6: Find maximum time or unreachable (-1)
        int maxTime = 0;
        for (int i = 1; i <= N; i++) {
            if (dist[i] == INF) {
                maxTime = -1;
                break;
            }
            maxTime = Math.max(maxTime, dist[i]);
        }

        // Step 7: Display result
        System.out.println("\nTime taken from node " + K + " to each node:");
        for (int i = 1; i <= N; i++) {
            if (dist[i] == INF)
                System.out.println("Node " + i + ": Not reachable (-1)");
            else
                System.out.println("Node " + i + ": " + dist[i]);
        }

        System.out.println("\nNetwork Delay Time = " + maxTime);
    }
}

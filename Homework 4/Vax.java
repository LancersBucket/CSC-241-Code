import java.util.ArrayList;
import java.util.Scanner;

public class Vax {
    private static int V;
    private static int[][] adjacencyMatrix;

    // Adds an edge in the matrix
    public static void addEdge(int u, int v) {
        adjacencyMatrix[u][v] = 1;
        adjacencyMatrix[v][u] = 1;
    }

    // Gets the adjacent edges of a vertex
    public static ArrayList<Integer> adjacentEdges(int u) {
        ArrayList<Integer> edges = new ArrayList<Integer>();
        for (int i = 1; i < V; i++) {
            if (i == u) {
                continue;
            } else {
                if (adjacencyMatrix[u][i] == 1) {
                    edges.add(i);
                }
            }
        }
        return edges;
    }

    // Checks if a number is prime (not including 1)
    public static boolean isPrime(int x) {
        if (x <= 1) {
            return false;
        } else {
            for (int i = 2; i <= Math.sqrt(x); i++) {
                if (x % i == 0) {
                    return false;
                }
            }
            return true;
        }
    }

    // BFS algorithim
    // Distance function is modified to account for the rule that:
    // Any road that connects x and y, will take MAX(x,y) amount of time to travel the road.
    public static int[] BFS(int start) {
        // Initialize the distance array
        int[] distance = new int[V];
        for (int i = 0; i < V; i++) {
            distance[i] = Integer.MAX_VALUE;
        }
        distance[start] = 0;
        
        ArrayList<Integer> queue = new ArrayList<Integer>();
        queue.add(start);

        while (!queue.isEmpty()) {
            int u = queue.remove(0);

            // For each edge, if it has not been visited yet, calculate the distance
            for (int edge : adjacentEdges(u)) {
                if (distance[edge] == Integer.MAX_VALUE) {
                    // The distance is the previous node, with the max number of the two nodes
                    distance[edge] = distance[u] + Math.max(edge, u);
                    queue.add(edge);
                }
            }
        }
        return distance;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Provide the number of villages: ");
        
        // Get input and skip to the next line
        // V + 1 because there isn't a 0th village
        V = scanner.nextInt() + 1; scanner.nextLine();
        adjacencyMatrix = new int[V][V];

        // Get the connections and split them by the comma for further processing
        System.out.print("Provide all the roads (u-v): ");
        String in = scanner.nextLine();
        scanner.close();
        String[] parts = in.split(", ");

        // Get each road connection and add them to the matrix
        for (String part : parts) {
            int u = Integer.parseInt(part.split("-")[0]);
            int v = Integer.parseInt(part.split("-")[1]);

            if (u >= 1 && u < V && v >= 1 && v < V) {
                addEdge(u, v);
            } else {
                System.out.println("Invalid input. Vertex should be between 1 and " + V);
            }
        }

        // Loop over each village to calculate the time
        for (int i = 1; i < V; i++) {
            // If the village number is a prime, we already have the vax
            // No need to do further processing
            if (isPrime(i)) {
                System.out.print("0 ");
                continue;
            }

            // If the village has no edges, it is unreachable
            if (adjacentEdges(i).isEmpty()) {
                System.out.print("-1 ");
                continue;
            }

            // Otherwise, we need to do BFS.
            int[] dis = BFS(i);
            int min = Integer.MAX_VALUE;

            // Loop over the distance of each village
            for (int j = 1; j < V; j++) {
                int d = dis[j];

                // If the village is not a prime, it doesn't have the vax, so it doesn't matter
                if (!isPrime(j)) {
                    continue;
                }

                // If d is MAX_VALUE or 0, we cannot reach it, or it is this village
                // Set to -1 to let the next step know we don't care about it
                if (d == Integer.MAX_VALUE || d == 0) {
                    d = -1;
                }

                // If it is a valid connection, get the minimum distance between all of them
                if (d != -1) {
                    min = Math.min(min, d);
                }
            }
            System.out.print(min + " ");
        }
    }   
}
import java.util.ArrayList;
import java.util.Scanner;

public class Invert {
    public static int V;
    public static int[][] graph;

    public static int[][] reverseGraph(int[][] graph) {
        int[][] invertGraph = new int[V][V];
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                if (graph[i][j] == 1) {
                    invertGraph[j][i] = 1;
                }
            }
        }
        return invertGraph;
    }

    public static void countInDegree(int[][] graph) {
        // Find the nodes with the maximum node in-degree
        int max = 0;
        ArrayList<Integer> nodes = new ArrayList<Integer>();

        // Loop though each node to get the maximum in-degree,
        // adding it to the nodes list if it is equal to the current max.
        // Otherwise clear the list.
        for (int i = 0; i < V; i++) {
            int inDegree = 0;
            for (int j = 0; j < V; j++) {
                inDegree += graph[j][i];
            }
            if (inDegree > max) {
                max = inDegree;
                nodes.clear();
                nodes.add(i);
            } else if (inDegree == max) {
                nodes.add(i);
            }
        }

        // Display the results fancilly 
        for (int i = 0; i < nodes.size(); i++) {
            if (nodes.size() > 1) {
                if (i == nodes.size() - 1) {
                    System.out.print("Node-" + nodes.get(i) + " have");
                } else {
                    System.out.print("Node-" + nodes.get(i) + " and ");
                }
            } else {
                System.out.print("Node-" + nodes.get(i) + " has");
            }
        }
        System.out.println(" the maximum in-degree of " + max);
    }
    
    public static void countOutDegree(int[][] graph) {
            // Find the nodes with the maximum out degree
            int max = 0;
            ArrayList<Integer> nodes = new ArrayList<Integer>();
    
            // Loop though each node to get the maximum out-degree,
            // adding it to the nodes list if it is equal to the current max.
            // Otherwise clear the list.
            for (int i = 0; i < V; i++) {
                int inDegree = 0;
                for (int j = 0; j < V; j++) {
                    inDegree += graph[i][j];
                }
                if (inDegree > max) {
                    max = inDegree;
                    nodes.clear();
                    nodes.add(i);
                } else if (inDegree == max) {
                    nodes.add(i);
                }
            }
            
            // Display the results fancilly
            for (int i = 0; i < nodes.size(); i++) {
                if (nodes.size() > 1) {
                    if (i == nodes.size()-1) {
                        System.out.print("Node-" + nodes.get(i) + " have");
                    } else {
                        System.out.print("Node-" + nodes.get(i) + " and ");
                    }
                } else {
                    System.out.print("Node-" + nodes.get(i) + " has");
                }
            }
            System.out.println(" the maximum out-degree of " + max);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of vertices: ");
        V = scanner.nextInt();

        graph = new int[V][V];

        System.out.println("Enter edges (u v), -1 -1 to exit:");
        while (true) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            if (u == -1 || v == -1) {
                break;
            }

            if (u >= 0 && u < V && v >= 0 && v < V) {
                graph[u][v] = 1;
            } else {
                System.out.println("Invalid input. Vertex should be between 0 and " + (V - 1));
            }
        }

        scanner.close();

        // Invert the graph and count the in-degree and out-degree
        int[][] invertGraph = reverseGraph(graph);
        countInDegree(invertGraph);
        countOutDegree(invertGraph);
    }
}

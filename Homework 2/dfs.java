import java.util.*;

public class dfs {
    public static int time = 0;
    public static int[] color = new int[8];
    public static Map<Integer, List<Integer>> graph = new HashMap<>();
    public static int[] d = new int[8];
    public static int[] f = new int[8];

    public static void dfsRecursive(Integer node) {
        time++;
        d[node] = time;

        color[node] = 1;

        for (Integer neighbor : graph.get(node)) {
            if (color[neighbor] == 0) {
                dfsRecursive(neighbor);
            }
        }

        color[node] = 2;
        time++;
        f[node] = time;
    }

    public static void main(String[] args) {
        graph.put(0, Arrays.asList(2, 3,4,5));
        graph.put(1, Arrays.asList(4, 5, 6));
        graph.put(2, Arrays.asList(3, 4));
        graph.put(3, Arrays.asList(5, 7));
        graph.put(4, Arrays.asList(5));
        graph.put(5, Arrays.asList());
        graph.put(6, Arrays.asList(5));
        graph.put(7, Arrays.asList(5, 6));

        dfsRecursive(6);

        // If the dfs is ended early, make sure to loop though
        // all unvisited nodes (starting from 0) and call dfsRecursive on them
        for (int i = 0; i < color.length-1; i++) {
            if (color[i] != 2) {
                dfsRecursive(i);
            }
        }

        // Print the discovery and finish times of each node
        for (int i = 0; i < d.length; i++) {
            System.out.println("Node " + i + " | d: " + d[i] + " f: " + f[i]);
        }

        System.out.println("\nJob Schedule:");

        // Because the time is stored positionally in f, we need to
        // sort the times in decending order while extracting the original node number
        // This is pretty nasty code, but whatever, it gets the job done
        int count = 0;
        int max = 0;
        int absmax = 0;
        int pos = 0;

        while (count < 8) {
            for (int i = 0; i < f.length; i++) {
                if (f[i] > max && (absmax == 0 || f[i] < absmax)) {
                    max = f[i];
                    pos = i;
                }
            }
            System.out.print(pos + " ");
            absmax = max;
            max = 0;
            count++;
        }
    }
}

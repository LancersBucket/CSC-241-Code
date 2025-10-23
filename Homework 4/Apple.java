import java.util.Scanner;

public class Apple {
    public static int H;
    public static int W;
    public static int[][] graph;

    // Helper function to print the current state of the graph
    public static void printGraph() {
        for (int j = 0; j < H; j++) {
            for (int i = 0; i < W; i++) {
                System.out.print(graph[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static boolean step() {
        // Flag variable to ensure step has a change
        boolean stepped = false;
        for (int j = 0; j < H; j++) {
            for (int i = 0; i < W; i++) {
                // If the current cell is rotten, loop though each
                // cardinal cell and update to state 3 (rotting).
                // It needs to be 3 instead of 2 so the algorithim does
                // not accidently rot cells it can't reach in the current state.

                // If it rots an apple, a step has been taken
                if (graph[i][j] == 2) {
                    if (i > 0 && graph[i-1][j] == 1) {
                        graph[i-1][j] = 3;
                        stepped = true;
                    }
                    if (i < (W-1) && graph[i+1][j] == 1) {
                        graph[i+1][j] = 3;
                        stepped = true;
                    }
                    if (j > 0 && graph[i][j-1] == 1) {
                        graph[i][j-1] = 3;
                        stepped = true;
                    }
                    if (j < (H-1) && graph[i][j+1] == 1) {
                        graph[i][j+1] = 3;
                        stepped = true;
                    }
                }
            }
        }

        // If no apple was rotted, the solution is invalid.
        // This will not always return false because main will check
        // If every apple is rotted before taking a step.
        if (!stepped) {
            return false;
        }

        // Loop over each rotting apple, and update to rotted.
        for (int j = 0; j < H; j++) {
            for (int i = 0; i < W; i++) {
                if (graph[i][j] == 3) {
                    graph[i][j] = 2;
                }
            }
        }

        return true;
    }

    // Loop over each cell and check if everything is rotten (no fresh)
    public static boolean allRot() {
        for (int j = 0; j < H; j++) {
            for (int i = 0; i < W; i++) {
                if (graph[i][j] == 1) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        // Inputs
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the width and height (w h): ");
        W = scanner.nextInt();
        H = scanner.nextInt();

        graph = new int[W][H];

        // Get cell information. Since graph is initalized to 0,
        // empty cells do not need to be provided
        // 1 is fresh, and 2 is rotten.
        System.out.println("Enter the cell and state (i j s), -1 -1 to exit:\ns = 1: Fresh\ns = 2: Rotten");
        while (true) {
            int i = scanner.nextInt();
            int j = scanner.nextInt();
            int s = scanner.nextInt();

            // If any value is -1, exit input loop
            if (i == -1 || j == -1 || s == -1) {
                break;
            }

            // Check bounds for i, j, and s, otherwise it's invalid
            if (i >= 0 && i < W && j >= 0 && j < H) {
                if (s > 0 && s < 3) {
                    graph[i][j] = s;
                }
                else {
                    System.out.println("Invalid input. s should be 1 or 2");
                }
            } else {
                System.out.println("Invalid input. i should be between 0 and " + (W - 1) + " j should be between 0 and" + (H - 1));
            }
        }

        scanner.close();

        // Print the initial state of the graph
        System.out.println("\nInitial Graph:");
        printGraph();

        // Set time to zero
        int t = 0;

        // Check if everything is rotten, if not, loop
        while (!allRot()) {
            // Run a time step, if stepped is false,
            // there was no change from the last step,
            // so set t to -1 (invalid) and exit loop
            boolean stepped = step();
            if (!stepped) {
                t = -1;
                break;
            }

            // Increment t and display current graph
            t++;
            System.out.println("After " + t*24 + " hours:");
            printGraph();
        }

        // If t == -1, it is invalid, otherwise we found a solution
        System.out.print("Total time: ");
        if (t != -1) {
            System.out.println(t*24 + " hours");
        }
        else {
            System.out.println("-1 hours (Invalid, can not rot all apples)");
        }
    }
}

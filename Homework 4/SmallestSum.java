import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

class NodeSum implements Comparable<NodeSum> {
    // Class that stores the val and pointers to get the val
    public int val;
    public int[] pointers;

    public NodeSum(int val, int[] pointers) {
        this.val = val;
        this.pointers = pointers;
    }

    // compareTo, just checks the sums, used for combos.sort();
    public int compareTo(NodeSum o) {
        return Integer.compare(this.val, o.val);
    }

    // Compares the provided pointers with the object's pointers
    // Used in checking if a pointer set was used
    public boolean equals(int[] obj) {
        for (int i = 0; i < this.pointers.length; i++) {
            if (this.pointers[i] != obj[i]) {
                return false;
            }
        }
        return true;
    }
}

public class SmallestSum {
    static int[][] arrs;
    static int k;

    static void print(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    static void print2d(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input
        while (scanner.hasNextInt()) {
            k = scanner.nextInt();
            arrs = new int[k][k];

            for (int i = 0; i < k; i++) {
                for (int j = 0; j < k; j++) {
                    arrs[i][j] = scanner.nextInt();
                }
                Arrays.sort(arrs[i]);
                
            }
        }
        scanner.close();

        // Initalize pointers into the arrays
        int[] pointers = new int[k];
        // Initalize list of used combinations of pointers (along with their sums)
        ArrayList<NodeSum> combos = new ArrayList<NodeSum>();
        
        // Get the smallest sum and add it to combos
        int sum = 0;
        for (int i = 0; i < k; i++) {
            sum += arrs[i][pointers[i]];
        }
        combos.add(new NodeSum(sum, pointers.clone()));

        // Initalize the results array, and loop k times
        int[] results = new int[k];
        for (int i = 0; i < k; i++) {
            // Get the ith combo, and get the pointers used and add the sum to results
            NodeSum n0 = combos.get(i);
            int[] current = n0.pointers.clone();
            results[i] = n0.val;

            // Loop over each potential change in pointers
            for (int j = 0; j < k; j++) {
                // Reset the sum for the calculations
                sum = 0;

                // If current[j] can be increased (avoiding an IndexOutOfBounds Exception), then do it
                if (current[j] < k-1) {
                    current[j]++;
                }

                // Check to make sure the current combination hasn't been checked already
                // If so, skip it, and clean up the pointers for the next iteration
                boolean eq = false;
                for (NodeSum comb : combos) {
                    if (comb.equals(current)) {
                        eq = true;
                        break;
                    } 
                }
                if (eq) {
                    if (current[j] != k-1) {
                        current[j]--;
                    }
                    continue;
                }

                // Get the sum from the current pointers and add them to the used pointers
                for (int h = 0; h < k; h++) {
                    sum += arrs[h][current[h]];
                }
                combos.add(new NodeSum(sum, current.clone()));

                // Cleanup pointer[j] increase
                if (current[j] != k-1) {
                    current[j]--;
                }
            }

            // Sort the used combos, this probably isn't needed, but it's there just in case
            combos.sort(null);
        }

        print(results);
    }
}
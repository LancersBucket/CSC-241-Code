import java.util.*;

public class Seating {
    static List<Integer>[] v = new ArrayList[200];
    static int[] colors = new int[200];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Initialize adjacency list
        for (int i = 0; i < 200; i++) {
            v[i] = new ArrayList<>();
        }

        while (true) {
            int n = sc.nextInt();
            if (n == 0) break;

            int l = sc.nextInt();
            for (int i = 0; i < l; i++) {
                int a = sc.nextInt();
                int b = sc.nextInt();
                v[a].add(b);
                v[b].add(a);
            }

            // Call processing logic here 
            if (process()) {
                System.out.println("SEATING POSSIBLE");
            } else {
                System.out.println("SEATING NOT POSSIBLE");
            }

            // Clear adjacency list for next test case
            for (int i = 0; i < n; i++) {
                v[i].clear();
                colors[i] = 0;
            }
        }

        sc.close();
    }
    static boolean process() {
        for (int i = 0; i < v.length; i++) {
            if (v[i].isEmpty()) {
                continue;
            }

            if (colors[i] == 0) {
                colors[i] = 1;
            }

            for (int j : v[i]) {
                if (colors[j] == 0) {
                    if (colors[i] == 1) {
                        colors[j] = 2;
                    } else {
                        colors[j] = 1;
                    }
                } else if (colors[j] == colors[i]) {
                    return false;
                }
            }
        }
        return true;
    }
}

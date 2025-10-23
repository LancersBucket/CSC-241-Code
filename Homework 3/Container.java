import java.util.ArrayList;
import java.util.Scanner;

public class Container {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String s = in.next();
        int i = 1;
        while (!s.equals("end")) {
            int sol = solve(s);
            System.out.println("Case " + i + ": " + sol);
            s = in.next();
            i++;
        }
        in.close();
    }

    static int solve(String s) {
        // Generate stacks, since max characters is 100,
        // there can only ever be 100 characters in a stack/100 stacks.
        char[][] stacks = new char[100][100];

        // Count the number of used stacks.
        int usedStacks = 0;

        // Count the number of unique characters.
        // Because I used a greedy approach for the solver,
        // It has the potential to use more stacks than actually needed.
        // But the stacks should never exceed the number of unique characters.
        ArrayList<Character> unique = new ArrayList<>();
        
        // Loop over each character in the string
        for (String schar : s.split("")) {
            char c = schar.charAt(0);

            // Add the character to the unique list if it is not already present.
            if (!unique.contains(c)) {
                unique.add(c);
            }

            // If the number of used stacks is zero, there are no stacks,
            // so initialize the first one
            if (usedStacks == 0) {
                stacks[0][0] = c;
                usedStacks++;
                continue;
            }

            // Flag to check if the character was added
            boolean added = false;
            // Loop over each stack
            for (int i = 0; i < usedStacks; i++) {
                // Loop over each character in the stack
                for (int k = 0; k < stacks[i].length; k++) {
                    // If the current char is not 0, then there is something there,
                    // so we can skip it until we find a slot that is empty.
                    if (stacks[i][k] != 0) {
                        continue;
                    }
                    // Ensure that k > 0 to make sure there is an element before it and
                    // make sure that the current char is empty
                    if (k > 0 && stacks[i][k] == 0) {
                        // If the current char is less than the previous one (alphabetical order),
                        // Then we can safely add it to the stack.
                        if (stacks[i][k - 1] >= c) {
                            stacks[i][k] = c;
                            added = true;
                        }

                        // Once we complete that, we can break out of the stack loops.
                        break;
                    }
                }
                // Break out again if the character was added.
                if (added) break;
            }

            // If the character was not added to any stack, it needs to be put into a new one.
            if (!added) {
                stacks[usedStacks][0] = c;
                usedStacks++;
            }
        }

        // Return the minimum number of stacks needed.
        // This is either the number of used stacks, or the number of unique characters,
        // depending on which is smaller. 
        return Math.min(usedStacks, unique.size());
    }
}

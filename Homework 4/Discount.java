import java.util.Arrays;
import java.util.Scanner;

public class Discount {
    static int numItems;
    static int minPrice;
    static int[] items;
    static boolean[] marked;

    public static void main(String[] args) {
        // Get user input
        Scanner scanner = new Scanner(System.in);
        
        numItems = scanner.nextInt();
        minPrice = scanner.nextInt();

        items = new int[numItems];
        marked = new boolean[numItems];
        for (int i = 0; i < numItems; i++) {
            items[i] = scanner.nextInt();
        }
        scanner.close();

        // First sort items from least to greatest
        Arrays.sort(items);

        // Loop over each element in items.
        for (int i = 0; i < numItems; i++) {
            // Loop over each following element in items.
            for (int j = i+1; j < numItems; j++) {
                // If the two items combined are <= the minPrice, both are valid to be marked
                if (items[i] + items[j] <= minPrice) {
                    marked[i] = true;
                    marked[j] = true;
                }
                // Otherwise, it is not a valid combination, and the other item should be unmarked
                // We only need to unmark the compared item, because item[i] will never be marked true
                // if item[i] + item[j] is greater than minPrice
                // Ex: minPrice = 5, 1+5 > minPrice, 1+6 > minPrice, etc
                else {
                    marked[j] = false;
                }
            }
        }

        // Count the number of marked items for output
        int count = 0;
        for (int i = 0; i < numItems; i++) {
            if (marked[i]) count++;
        }
        System.out.println(count);
    }
}
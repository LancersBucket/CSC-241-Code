import java.util.Scanner;

// Definition of ListNode class representing a node in a linked list
class ListNode {
    int val;        // Value of the node
    ListNode next;  // Reference to the next node in the list

    // Constructor to initialize a node with a given value
    ListNode(int val) {
        this.val = val;
    }
}

// Main class containing the main method for testing the merging of two sorted lists
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get the number of items for the first list from the user
        System.out.print("Enter the number of items for the first list: ");
        int n1 = scanner.nextInt();
        // Create the first sorted list
        ListNode l1 = createList(n1);

        // Get the number of items for the second list from the user
        System.out.print("Enter the number of items for the second list: ");
        int n2 = scanner.nextInt();
        // Create the second sorted list
        ListNode l2 = createList(n2);

        // Creating an instance of MergeTwoSortedLists class to merge the two lists
        MergeTwoSortedLists merger = new MergeTwoSortedLists();
        // Merging the two sorted lists
        ListNode mergedList = merger.mergeTwoLists(l1, l2);

        // Printing the merged list
        System.out.println("Merged list:");
        while (mergedList != null) {
            System.out.print(mergedList.val + " ");
            mergedList = mergedList.next;
        }

        // Close the scanner
        scanner.close();
    }

    // Method to create a sorted list with the given number of items
    private static ListNode createList(int n) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the items of the list:");
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int i = 0; i < n; i++) {
            int val = scanner.nextInt();
            current.next = new ListNode(val);
            current = current.next;
        }
        scanner.close();
        return dummy.next;
    }

    // Class containing the method to merge two sorted linked lists
    static class MergeTwoSortedLists {
        // Method to merge two sorted linked lists
        public ListNode mergeTwoLists(ListNode l1, ListNode l2) {
            // Dummy node to simplify the code
            ListNode dummy = new ListNode(0);
            // Pointer to the current node in the merged list
            ListNode current = dummy;

            // Loop over every node in l1
            while (l1 != null) {
                // If the next node is not null, there are more values to traverse
                if (current.next != null) {
                    // If the node value of l1 is less than the next node value,
                    // we need to insert this node here
                    if (l1.val <= current.next.val) {
                        // Save the next node in the list in a temp var
                        ListNode oldNext = current.next;

                        // Set the next node in the list to l1
                        current.next = l1;

                        // Save l1's next node in a temp var
                        ListNode l1Next = l1.next;

                        // Set l1's next node to the rest of the old list
                        l1.next = oldNext;

                        // Restore l1 from it's next node
                        l1 = l1Next;

                        // Reset current back to dummy
                        // This is so items can be sorted correctly, first checking from
                        // the beginning of the new list
                        current = dummy;
                    }
                    // Otherwise if the next node value is less than l1's value
                    // we can continue to traverse the new list until a node's value is greater
                    else {
                        current = current.next;
                    }
                }
                // If the node is null, then we reached the end of the list
                // Therefore, we need to append the current node to the end
                else {
                    // Set the next node to l1
                    current.next = l1;

                    // Store l1's next node in tmp
                    ListNode tmp = l1.next;

                    // Set l1.next to null, this is so the entire list of l1 isn't transfered into the new one
                    l1.next = null;
                    
                    // Restore l1 to the next node
                    l1 = tmp;

                    // Reset current
                    current = dummy;
                }
            }

            // Reset current back to dummy
            // This may not be strictly necessary, but I am doing it to
            // ensure that current is the start of the list
            current = dummy;
            // Loop over every node in l2
            while (l2 != null) {
                // If the next node is not null, there are more values to traverse
                if (current.next != null) {
                    // If the node value of l1 is less than the next node value,
                    // we need to insert this node here
                    if (l2.val <= current.next.val) {
                        // Save the next node in the list in a temp var
                        ListNode oldNext = current.next;
                        // Set the next node in the list to l2
                        current.next = l2;
                        // Save l2's next node in a temp var
                        ListNode l2Next = l2.next;
                        // Set l2's next node to the rest of the old list
                        l2.next = oldNext;
                        // Restore l2 from it's next node
                        l2 = l2Next;
                        // Reset current back to dummy
                        // This is so items can be sorted correctly, first checking from
                        // the beginning of the new list
                        current = dummy;
                    }
                    // Otherwise if the next node value is less than l1's value
                    // we can continue to traverse the new list until a node's value is greater
                    else {
                        current = current.next;
                    }
                }
                // If the node is null, then we reached the end of the list
                // Therefore, we need to append the current node to the end
                else {
                    // Set the next node to l2
                    current.next = l2;
                    // Store l2's next node in tmp
                    ListNode tmp = l2.next;
                    // Set l2.next to null, this is so the entire list of l2 isn't transfered into the new one
                    l2.next = null;
                    // Restore l2 to the next node
                    l2 = tmp;
                    // Reset current
                    current = dummy;
                }
            }

            // Return the head of the merged list (excluding the dummy node)
            return dummy.next;
        }
    }
}

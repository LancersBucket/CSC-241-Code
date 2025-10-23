import java.util.Scanner;

public class Question4 {
    public static int countConsonants(String s, UniqueChar list) {
        // Get the first character in the string, and normalize it to upper case
        String tmp = s.substring(0,1).toUpperCase();

        // If the total string length is 1 then we reached the base case
        if (s.length() == 1) {
            // Uses regex to look for upercase consonants.
            // Similar to [^AEIOU], except it doesn't match non-letter characters
            if (tmp.matches("[B-DF-HJ-NP-TV-Z]")) {
                // If we found a consonant, we need to check if it is in the UniqueChar list and add it if it is not
                if (!list.contains(tmp.charAt(0))) {
                    list.addNode(tmp.charAt(0));
                }
                return 1;
            } else {
                return 0;
            } 
        } else {
            // Similar to if s is length one, except we have to recurse to the next part of the string
            if (tmp.matches("[B-DF-HJ-NP-TV-Z]")) {
                if (!list.contains(tmp.charAt(0))) {
                    list.addNode(tmp.charAt(0));
                }
                // Add one, and check the next part of the string by removing the first character
                return 1 + countConsonants(s.substring(1), list);
            } else {
                return countConsonants(s.substring(1), list);
            }
        }
    }
    public static void main(String[] args) {
        // Initalize unique consonants list
        UniqueChar list = new UniqueChar();

        // Init Scanner for user input
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the string: ");
        String S = in.nextLine();

        // Print the total count of consonants
        System.out.print(countConsonants(S, list) + " ");
        // Print the unique consonants
        System.out.println(list.toString());

        in.close();
    }
}

// Linked List to store unique consonants
class UniqueChar {
    Node head;
    public void addNode(char val) {
        // Adds a head if it is null, otherwise add the node to the end
        if (head == null) {
            head = new Node(val);
        } else {
            head.addNode(val);
        }
    }

    // Method to check if any node in the LL contains a character
    public boolean contains(char val) {
        if (head != null) {
            return head.checkVal(val);
        } else {
            return false;
        }
    }

    // Override the toString method to display the unique characters
    public String toString() {
        // If the head is not null, there is stuff to display. Otherwise return an empty list.
        if (head != null) {
            return "(" + head.toString() + ")";
        }
        return "()";
    }
}

// Node class for UniqueChar
class Node {
    public char val;
    public Node next;
    Node(char val) {
        this.val = val;
    }

    // Adds a node. If the next one is null then add it, otherwise pass it down to the next one.
    public void addNode(char val) {
        if (next == null) {
            next = new Node(val);
        } else {
            next.addNode(val);
        }
    }

    public boolean checkVal(char val) {
        // If this node has it, we found it
        if (this.val == val) {
            return true;
        } else {
            // Otherwise we need to check the next one, but if that node is null the character doesn't exist.
            if (next != null) {
                return next.checkVal(val);
            } else {
                return false;
            }
        }
    }

    // Return the value of this node and the next
    public String toString() {
        if (next != null) {
            return String.valueOf(val) + ", " + next.toString();
        }
        // If the next node is null just return this node's value
        return String.valueOf(val);
    }
}
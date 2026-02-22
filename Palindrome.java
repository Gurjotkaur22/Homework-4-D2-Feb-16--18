/**
 * CS146 - Assignment 2
 * Palindrome Linked List
 *
 * A palindrome reads the same forward and backward.
 * Examples:
 *  1 -> 2 -> 3 -> 2 -> 1  (palindrome)
 *  10 -> 20 -> 20 -> 10   (palindrome)
 *  5 -> 10 -> 17          (not palindrome)
 */
public class Palindrome {

    // ---------------------------
    // Node Class (Singly Linked)
    // ---------------------------
    static class Node {
        int key;
        Node next;

        Node(int key) {
            this.key = key;
            this.next = null;
        }
    }

    // ---------------------------
    // Assignment 2: Palindrome Linked List
    // ---------------------------

    /**
     * Checks if a singly linked list is a palindrome.
     *
     * Approach:
     *  1) Use slow/fast pointers to find the middle
     *  2) Reverse the second half
     *  3) Compare the first half with the reversed second half
     *  4) (Optional) Restore the list by reversing second half back
     *
     * Time:  O(n)
     * Space: O(1)
     */
    public static boolean isPalindrome(Node head) {
        if (head == null || head.next == null) return true;

        // 1) Find middle
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // If odd length, fast is not null; skip middle element
        if (fast != null) {
            slow = slow.next;
        }

        // 2) Reverse second half
        Node secondHalfHead = reverseList(slow);

        // 3) Compare
        Node p1 = head;
        Node p2 = secondHalfHead;
        boolean ok = true;

        while (p2 != null) {
            if (p1.key != p2.key) {
                ok = false;
                break;
            }
            p1 = p1.next;
            p2 = p2.next;
        }

        // 4) Restore list (good practice)
        reverseList(secondHalfHead);

        return ok;
    }

    /**
     * Reverses a singly linked list and returns the new head.
     */
    private static Node reverseList(Node head) {
        Node prev = null;
        Node cur = head;

        while (cur != null) {
            Node next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }

        return prev;
    }

    // ---------------------------
    // Helper: Build list in the given order
    // Example: buildList(1,2,3) => 1->2->3->null
    // ---------------------------
    public static Node buildList(int... values) {
        Node head = null;
        Node tail = null;

        for (int v : values) {
            Node node = new Node(v);
            if (head == null) {
                head = node;
                tail = node;
            } else {
                tail.next = node;
                tail = node;
            }
        }
        return head;
    }

    // Helper: Print list
    public static void printList(Node head) {
        Node cur = head;
        while (cur != null) {
            System.out.printf("%d -> ", cur.key);
            cur = cur.next;
        }
        System.out.printf("null%n");
    }

    // ---------------------------
    // Main Demo
    // ---------------------------
    public static void main(String[] args) {

        Node a = buildList(1, 2, 3, 2, 1);
        Node b = buildList(10, 20, 20, 10);
        Node c = buildList(5, 10, 17);

        System.out.printf("List A: ");
        printList(a);
        System.out.printf("Palindrome? %b%n%n", isPalindrome(a));

        System.out.printf("List B: ");
        printList(b);
        System.out.printf("Palindrome? %b%n%n", isPalindrome(b));

        System.out.printf("List C: ");
        printList(c);
        System.out.printf("Palindrome? %b%n", isPalindrome(c));
    }
}
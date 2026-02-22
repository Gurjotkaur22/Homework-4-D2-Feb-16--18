/**
 * CS146 - Assignment 1
 * Implement Basic Linked List Operations (Singly Linked List)
 *
 * Operations:
 *  - LIST-INSERT(L, x): insert node x at head
 *  - LIST-SEARCH(L, k): search for key k
 *  - LIST-DELETE(L, x): delete node x (by reference)
 *
 * This file includes a main() demo:
 *  - create empty list
 *  - insert >= 3 nodes
 *  - print list
 *  - search for a node
 *  - delete a node by passing the node reference
 *  - print list again
 */
public class LinkedList {

    // ---------------------------
    // Node Class (Singly Linked)
    // ---------------------------
    static class Node {
        int key;      // value stored in the node
        Node next;    // pointer to the next node

        Node(int key) {
            this.key = key;
            this.next = null;
        }
    }

    // ---------------------------
    // LIST-INSERT(L, x)
    // Insert node x at the head and return new head.
    // ---------------------------
    public static Node listInsert(Node head, Node x) {
        x.next = head;
        return x;
    }

    // ---------------------------
    // LIST-SEARCH(L, k)
    // Return the first node with key == k, or null if not found.
    // ---------------------------
    public static Node listSearch(Node head, int key) {
        Node current = head;
        while (current != null) {
            if (current.key == key) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    // ---------------------------
    // LIST-DELETE(L, x)
    // Delete node x by reference and return updated head.
    // If x is not found, list remains unchanged.
    // ---------------------------
    public static Node listDelete(Node head, Node x) {
        if (head == null || x == null) return head;

        // Case 1: deleting the head node
        if (head == x) {
            return head.next;
        }

        // Case 2: find the node before x
        Node prev = head;
        while (prev.next != null && prev.next != x) {
            prev = prev.next;
        }

        // If found, bypass x
        if (prev.next == x) {
            prev.next = x.next;
        }

        return head;
    }

    // ---------------------------
    // Helper: Print list
    // Example: 30 -> 20 -> 10 -> null
    // ---------------------------
    public static void printList(Node head) {
        Node current = head;
        while (current != null) {
            System.out.printf("%d -> ", current.key);
            current = current.next;
        }
        System.out.printf("null%n");
    }

    // ---------------------------
    // Main Demo (Required)
    // ---------------------------
    public static void main(String[] args) {

        // 1) Create an empty list
        Node head = null;
        System.out.printf("Empty list:%n");
        printList(head);

        // 2) Insert at least three nodes at the head
        head = listInsert(head, new Node(10));
        head = listInsert(head, new Node(20));
        head = listInsert(head, new Node(30));

        System.out.printf("%nAfter inserting 3 nodes:%n");
        printList(head);

        // 3) Search for a node and print whether it was found
        int searchKey = 20;
        Node found = listSearch(head, searchKey);
        if (found != null) {
            System.out.printf("%nSearch key %d: FOUND%n", searchKey);
        } else {
            System.out.printf("%nSearch key %d: NOT FOUND%n", searchKey);
        }

        // 4) Delete one node by passing the node reference
        System.out.printf("Deleting node with key %d (by reference)%n", searchKey);
        head = listDelete(head, found);

        // 5) Print list again
        System.out.printf("%nList after deletion:%n");
        printList(head);
    }
}
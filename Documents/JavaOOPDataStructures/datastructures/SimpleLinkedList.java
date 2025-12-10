package datastructures;

/**
 * ============================================================================
 * SIMPLE LINKED LIST
 * ============================================================================
 * Unlike arrays, linked lists use nodes connected by pointers
 * 
 * Node structure:
 * [data | next] -> [data | next] -> [data | next] -> null
 * 
 * Advantages over arrays:
 * - Dynamic size (can grow/shrink)
 * - Easy to insert/delete in middle
 * 
 * Disadvantages:
 * - Can't access by index quickly (must traverse)
 * - Uses more memory (stores data + pointer)
 * ============================================================================
 */
public class SimpleLinkedList {
    
    // Node class - building block of linked list
    class Node {
        int data;
        Node next;  // Pointer to next node
        
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    
    private Node head;  // First node
    
    // Constructor
    public SimpleLinkedList() {
        this.head = null;
    }
    
    // Check if list is empty
    public boolean isEmpty() {
        return head == null;
    }
    
    // Add at beginning
    public void addFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head;  // Point new node to old head
        head = newNode;       // Make new node the head
        System.out.println("Added " + data + " at beginning");
    }
    
    // Add at end
    public void addLast(int data) {
        Node newNode = new Node(data);
        
        if (isEmpty()) {
            head = newNode;
            System.out.println("Added " + data + " (first node)");
            return;
        }
        
        // Traverse to last node
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
        System.out.println("Added " + data + " at end");
    }
    
    // Remove first node
    public void removeFirst() {
        if (isEmpty()) {
            System.out.println("List is empty!");
            return;
        }
        System.out.println("Removed: " + head.data);
        head = head.next;  // Move head to next node
    }
    
    // Display all nodes
    public void display() {
        if (isEmpty()) {
            System.out.println("List is empty");
            return;
        }
        
        System.out.print("List: ");
        Node current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println();
    }
    
    // Search for a value
    public boolean search(int data) {
        Node current = head;
        while (current != null) {
            if (current.data == data) {
                return true;
            }
            current = current.next;
        }
        return false;
    }
}

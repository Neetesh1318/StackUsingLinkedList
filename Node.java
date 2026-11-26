/**
 * Node.java
 * 
 * Represents a single node in a Singly Linked List.
 * Contains:
 * - data: the integer value stored in this node
 * - next: reference (pointer) to the next node in the chain
 * 
 * Part of Assignment: Implement Stack Using Linked List in Java
 */
public class Node {
    // Data stored in the node
    public int data;

    // Reference to the next node
    public Node next;

    /**
     * Constructor to create a new node with data.
     * When a node is created, its next reference is set to null.
     * 
     * @param data The integer value to store in the node
     */
    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}
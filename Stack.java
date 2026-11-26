/**
 * Stack.java
 * 
 * Stack implementation using a manually created Singly Linked List in Java.
 * Follows the LIFO (Last In, First Out) principle.
 * 
 * Restrictions followed:
 * - Does not use Java built-in Stack class.
 * - Does not use ArrayList, LinkedList or any Collection Framework.
 * - Created using custom Node and Singly Linked List logic.
 */
public class Stack {
    // Top reference pointing to the head of the linked list
    private Node top;

    // Total number of elements in the Stack
    private int currentSize;

    /**
     * Constructor to initialize an empty Stack.
     */
    public Stack() {
        this.top = null;
        this.currentSize = 0;
    }

    /**
     * 1. push(int data)
     * Inserts an element at the top of the Stack.
     * Time Complexity: O(1)
     * 
     * @param data The integer value to insert
     */
    public void push(int data) {
        // Create a new node with given data
        Node newNode = new Node(data);

        // Point newNode.next to current top
        newNode.next = top;

        // Move top reference to the new node
        top = newNode;

        // Increase element count
        currentSize++;
    }

    /**
     * Overloaded push for characters (for string & palindrome challenges).
     * 
     * @param ch Character to insert
     */
    public void push(char ch) {
        push((int) ch);
    }

    /**
     * 2. pop()
     * Removes and returns the top element.
     * If the Stack is empty, displays "Stack Underflow".
     * Time Complexity: O(1)
     * 
     * @return The popped element value, or -1 if empty
     */
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }

        // Store data of current top
        int poppedData = top.data;

        // Move top reference to next node
        top = top.next;

        // Decrease element count
        currentSize--;

        return poppedData;
    }

    /**
     * Helper pop for characters.
     * 
     * @return Popped char or '\0' on underflow
     */
    public char popChar() {
        int val = pop();
        if (val == -1) {
            return '\0';
        }
        return (char) val;
    }

    /**
     * 3. peek()
     * Returns the top element without removing it.
     * If the Stack is empty, displays "Stack Underflow".
     * Time Complexity: O(1)
     * 
     * @return The top element value, or -1 if empty
     */
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }
        return top.data;
    }

    /**
     * 4. isEmpty()
     * Checks whether the Stack is empty.
     * Time Complexity: O(1)
     * 
     * @return true if Stack is empty, false otherwise
     */
    public boolean isEmpty() {
        return top == null;
    }

    /**
     * 5. size()
     * Returns the total number of elements in the Stack.
     * Time Complexity: O(1)
     * 
     * @return Count of elements
     */
    public int size() {
        return currentSize;
    }

    /**
     * 6. display()
     * Displays all elements from top to bottom formatted as:
     * 30 -> 20 -> 10
     * Time Complexity: O(n)
     */
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }

        Node current = top;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println();
    }

    /**
     * Returns reference to the top Node of the linked list.
     * 
     * @return Top node reference
     */
    public Node getTop() {
        return top;
    }

    /**
     * Challenge 4: Find the middle element of a Stack using Linked List.
     * Uses Fast and Slow pointer (Tortoise and Hare) technique directly on the nodes.
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     * 
     * @return Middle element value, or -1 if empty
     */
    public int findMiddleElement() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }

        Node slow = top;
        Node fast = top;

        // Traverse using slow (1 step) and fast (2 steps)
        while (fast != null && fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow.data;
    }
}
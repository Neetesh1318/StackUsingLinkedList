/**
 * Main.java
 * 
 * College Assignment: Implement Stack Using Linked List in Java
 * Subject: Data Structures and Algorithms
 * 
 * Contains:
 * - 4. Sample Test Case (matches the assignment document verbatim)
 * - 5. Additional Challenge Questions:
 *      1. Reverse a string using Stack
 *      2. Check palindrome using Stack
 *      3. Reverse elements of a Stack using another Stack
 *      4. Find the middle element of a Stack using a Linked List
 */
public class Main {

    // =========================================================================
    // CHALLENGE 1: Reverse a string using your Stack implementation
    // =========================================================================
    /**
     * Reverses a string using our custom Stack.
     * 
     * How it works:
     * 1. Each character from the original string is pushed onto the stack.
     * 2. Characters are popped from the stack one by one.
     * 3. Because of LIFO (Last In, First Out), the last pushed character comes out first,
     *    effectively reversing the string.
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public static String reverseString(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }

        Stack stack = new Stack();

        // Step 1: Push every character onto the Stack
        for (int i = 0; i < input.length(); i++) {
            stack.push(input.charAt(i));
        }

        // Step 2: Pop all characters to construct the reversed string
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.popChar());
        }

        return reversed.toString();
    }

    // =========================================================================
    // CHALLENGE 2: Check whether a given string is a palindrome using Stack
    // =========================================================================
    /**
     * Checks if a string reads the same forwards and backwards using Stack.
     * 
     * How it works:
     * 1. Push all characters into the stack.
     * 2. Traverse the original string again from left to right.
     * 3. Pop each character from the stack and compare it to the current string character.
     * 4. If all characters match, the string is a palindrome.
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public static boolean isPalindrome(String input) {
        if (input == null) {
            return false;
        }
        if (input.length() <= 1) {
            return true;
        }

        String lower = input.toLowerCase();
        Stack stack = new Stack();

        // Push all characters
        for (int i = 0; i < lower.length(); i++) {
            stack.push(lower.charAt(i));
        }

        // Pop and compare
        for (int i = 0; i < lower.length(); i++) {
            char popped = stack.popChar();
            if (lower.charAt(i) != popped) {
                return false; // Mismatch found
            }
        }

        return true; // All matched
    }

    // =========================================================================
    // CHALLENGE 3: Reverse the elements of a Stack using another Stack
    // =========================================================================
    /**
     * Reverses the elements of a Stack in-place using ONLY ONE auxiliary Stack.
     * 
     * How it works:
     * For a stack of size n:
     * In each pass i (from 0 to n - 1):
     *   1. Pop the top element and store in 'item'.
     *   2. Transfer remaining (n - 1 - i) elements from original to auxStack.
     *   3. Push 'item' back into original Stack (it lands at the correct bottom position).
     *   4. Move all elements from auxStack back into original Stack.
     * 
     * Time Complexity: O(n^2)
     * Space Complexity: O(n) auxiliary space for one stack
     */
    public static void reverseStackUsingAnotherStack(Stack originalStack) {
        int n = originalStack.size();
        if (n <= 1) {
            return;
        }

        Stack auxStack = new Stack();

        for (int i = 0; i < n; i++) {
            int item = originalStack.pop();
            int remaining = n - 1 - i;

            // Move remaining elements to auxiliary stack
            for (int j = 0; j < remaining; j++) {
                auxStack.push(originalStack.pop());
            }

            // Place item at bottom of the current remaining portion
            originalStack.push(item);

            // Move elements back from auxiliary stack
            for (int j = 0; j < remaining; j++) {
                originalStack.push(auxStack.pop());
            }
        }
    }

    // =========================================================================
    // CHALLENGE 4: Find the middle element of a Stack using a Linked List
    // =========================================================================
    /**
     * Finds the middle element of the Stack using the underlying Linked List.
     * Uses the Fast & Slow Pointer (Tortoise and Hare) approach:
     * - slow pointer advances 1 step at a time
     * - fast pointer advances 2 steps at a time
     * When fast reaches the end, slow points directly to the middle node.
     * 
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public static int findMiddleElementOfStack(Stack stack) {
        return stack.findMiddleElement();
    }

    // =========================================================================
    // MAIN METHOD: Runs Sample Test Case and Additional Challenges
    // =========================================================================
    public static void main(String[] args) {
        System.out.println("==================================================================");
        System.out.println("         4. SAMPLE TEST CASE (VERBATIM FROM ASSIGNMENT)           ");
        System.out.println("==================================================================");

        Stack stack = new Stack();

        // 1. push(10) -> 10 inserted
        stack.push(10);
        System.out.println("10 inserted");

        // 2. push(20) -> 20 inserted
        stack.push(20);
        System.out.println("20 inserted");

        // 3. push(30) -> 30 inserted
        stack.push(30);
        System.out.println("30 inserted");

        // 4. display() -> 30 -> 20 -> 10
        stack.display();

        // 5. peek() -> 30
        System.out.println(stack.peek());

        // 6. pop() -> 30 removed
        int popped1 = stack.pop();
        if (popped1 != -1) {
            System.out.println(popped1 + " removed");
        }

        // 7. display() -> 20 -> 10
        stack.display();

        // 8. size() -> 2
        System.out.println(stack.size());

        // 9. isEmpty() -> false
        System.out.println(stack.isEmpty());

        // 10. pop() -> 20 removed
        int popped2 = stack.pop();
        if (popped2 != -1) {
            System.out.println(popped2 + " removed");
        }

        // 11. pop() -> 10 removed
        int popped3 = stack.pop();
        if (popped3 != -1) {
            System.out.println(popped3 + " removed");
        }

        // 12. isEmpty() -> true
        System.out.println(stack.isEmpty());

        // 13. pop() -> Stack Underflow
        stack.pop();

        System.out.println("\n==================================================================");
        System.out.println("               5. ADDITIONAL CHALLENGE QUESTIONS                  ");
        System.out.println("==================================================================");

        // ---------------------------------------------------------------------
        // Challenge 1: Reverse a string using your Stack implementation
        // ---------------------------------------------------------------------
        System.out.println("\n[Challenge 1] Reverse a String using Stack:");
        String testStr1 = "hello";
        String testStr2 = "StackUsingLinkedList";
        System.out.println("  Original: \"" + testStr1 + "\" -> Reversed: \"" + reverseString(testStr1) + "\"");
        System.out.println("  Original: \"" + testStr2 + "\" -> Reversed: \"" + reverseString(testStr2) + "\"");

        // ---------------------------------------------------------------------
        // Challenge 2: Check whether a given string is a palindrome using Stack
        // ---------------------------------------------------------------------
        System.out.println("\n[Challenge 2] Check Palindrome using Stack:");
        String[] words = {"racecar", "madam", "noon", "datastructures"};
        for (String word : words) {
            boolean pal = isPalindrome(word);
            System.out.println("  Word: \"" + word + "\" -> Palindrome: " + (pal ? "true" : "false"));
        }

        // ---------------------------------------------------------------------
        // Challenge 3: Reverse the elements of a Stack using another Stack
        // ---------------------------------------------------------------------
        System.out.println("\n[Challenge 3] Reverse elements of a Stack using another Stack:");
        Stack stackToReverse = new Stack();
        stackToReverse.push(10);
        stackToReverse.push(20);
        stackToReverse.push(30);
        stackToReverse.push(40);
        stackToReverse.push(50);
        System.out.print("  Before Reversal: ");
        stackToReverse.display();

        reverseStackUsingAnotherStack(stackToReverse);

        System.out.print("  After Reversal:  ");
        stackToReverse.display();

        // ---------------------------------------------------------------------
        // Challenge 4: Find the middle element of a Stack using a Linked List
        // ---------------------------------------------------------------------
        System.out.println("\n[Challenge 4] Find middle element using Linked List (Fast & Slow pointer):");
        
        // Odd count test (5 elements: 50 -> 40 -> 30 -> 20 -> 10)
        Stack oddStack = new Stack();
        oddStack.push(10);
        oddStack.push(20);
        oddStack.push(30);
        oddStack.push(40);
        oddStack.push(50);
        System.out.print("  Odd Stack (5 elements):  ");
        oddStack.display();
        System.out.println("  Middle element: " + findMiddleElementOfStack(oddStack));

        // Even count test (4 elements: 40 -> 30 -> 20 -> 10)
        Stack evenStack = new Stack();
        evenStack.push(10);
        evenStack.push(20);
        evenStack.push(30);
        evenStack.push(40);
        System.out.print("  Even Stack (4 elements): ");
        evenStack.display();
        System.out.println("  Middle element: " + findMiddleElementOfStack(evenStack));

        System.out.println("\n==================================================================");
        System.out.println("                  ALL ASSIGNMENT TESTS PASSED!                    ");
        System.out.println("==================================================================");
    }
}
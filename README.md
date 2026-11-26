# Stack Implementation Using Linked List in Java

**Subject:** Data Structures and Algorithms  
**Topic:** Stack Implementation Using Singly Linked List  
**Language:** Java (JDK 8+)  
**Difficulty:** Medium  
**Assignment by:** Prof. Ruchi Gupta (100 Points)

---

## 1. Project Overview

This project implements a complete **Stack data structure from scratch using a Singly Linked List in Java**, without using any Java Collection Framework (`java.util.Stack`, `java.util.ArrayList`, `java.util.LinkedList`, etc.).

A **Stack** operates on the **LIFO (Last In, First Out)** principle:
- The element added most recently is the first one to be removed.
- In our Singly Linked List implementation, all operations (`push`, `pop`, `peek`) occur at the **head of the linked list (`top`)**, ensuring optimal **$O(1)$ constant time performance**.

---

## 2. Project Directory Structure

```text
StackUsingLinkedList/
├── Node.java           # Singly linked list Node definition (data and next pointer)
├── Stack.java          # Custom Stack implementing LIFO linked list logic
├── Main.java           # Sample test case runner and 4 challenge solutions
├── README.md           # Documentation, complexity analysis, and Viva preparation
└── .gitignore          # Ignores compiled class files and editor directories
```

---

## 3. Required Methods & Complexity Analysis

| Operation | Method Signature | Description | Time Complexity | Space Complexity |
| :--- | :--- | :--- | :---: | :---: |
| **Push** | `push(int data)` | Inserts a new node at the `top` of the Stack | $O(1)$ | $O(1)$ |
| **Pop** | `pop()` | Removes and returns the `top` element; handles underflow | $O(1)$ | $O(1)$ |
| **Peek** | `peek()` | Returns the value at `top` without removing it | $O(1)$ | $O(1)$ |
| **Is Empty** | `isEmpty()` | Checks whether the Stack has zero elements | $O(1)$ | $O(1)$ |
| **Size** | `size()` | Returns the total count of elements currently in the Stack | $O(1)$ | $O(1)$ |
| **Display** | `display()` | Traverses and prints all nodes from top to bottom | $O(n)$ | $O(1)$ |

### Stack Underflow Handling
When `pop()` or `peek()` is invoked on an empty Stack (`top == null`), the system safely prints `"Stack Underflow"` to console and returns `-1`, preventing any `NullPointerException`.

---

## 4. Four Additional Challenge Questions

### Challenge 1: Reverse a String using Stack
- **Idea:** Take advantage of the LIFO property of stacks.
- **Algorithm:**
  1. Iterate through the string from left to right and push each character into the stack.
  2. Pop characters one by one from the stack and append them to a new string until the stack is empty.
  3. Because the last character entered is popped first, the resulting string is reversed.
- **Time Complexity:** $O(n)$ | **Space Complexity:** $O(n)$

### Challenge 2: Check Palindrome using Stack
- **Idea:** A palindrome reads identical forwards and backwards (e.g., `"racecar"`, `"madam"`).
- **Algorithm:**
  1. Push all characters of the word into the stack.
  2. Iterate through the word again from index 0.
  3. At each character, pop an element from the stack and compare.
  4. If all characters match, the word is a palindrome; if any mismatch occurs, it is not.
- **Time Complexity:** $O(n)$ | **Space Complexity:** $O(n)$

### Challenge 3: Reverse elements of a Stack using another Stack
- **Idea:** Reverse the contents of the stack in-place using only **one auxiliary stack**.
- **Algorithm:**
  For a stack of size $n$, iterate $i$ from $0$ to $n - 1$:
  1. Pop the top element and store it in a variable `item`.
  2. Move the remaining $(n - 1 - i)$ elements from original stack to `auxStack`.
  3. Push `item` back into original stack (it lands at the correct bottom position).
  4. Move the elements from `auxStack` back into original stack.
- **Time Complexity:** $O(n^2)$ | **Space Complexity:** $O(n)$ auxiliary space

### Challenge 4: Find Middle Element of Stack using Linked List
- **Idea:** Find the middle node without destroying or popping the stack.
- **Algorithm (Tortoise and Hare / Fast & Slow pointer):**
  1. Initialize two pointers at `top`: `slow = top` and `fast = top`.
  2. Advance `slow` by 1 node (`slow = slow.next`) while advancing `fast` by 2 nodes (`fast = fast.next.next`).
  3. When `fast` reaches the end of the linked list, `slow` is positioned exactly at the middle element.
- **Time Complexity:** $O(n)$ | **Space Complexity:** $O(1)$ (In-place pointer traversal)

---

## 5. How to Compile and Run

### Prerequisites
- Java Development Kit (JDK 8 or newer). Verified on Java 26.

### Steps (Windows PowerShell / Command Prompt)

1. Open PowerShell and navigate to the project directory:
   ```powershell
   cd C:\Users\avnes\.gemini\antigravity\scratch\StackUsingLinkedList
   ```

2. Compile all Java files:
   ```powershell
   javac *.java
   ```

3. Run the driver program:
   ```powershell
   java Main
   ```

---

## 6. Sample Program Output

```text
==================================================================
         4. SAMPLE TEST CASE (VERBATIM FROM ASSIGNMENT)           
==================================================================
10 inserted
20 inserted
30 inserted
30 -> 20 -> 10
30
30 removed
20 -> 10
2
false
20 removed
10 removed
true
Stack Underflow

==================================================================
               5. ADDITIONAL CHALLENGE QUESTIONS                  
==================================================================

[Challenge 1] Reverse a String using Stack:
  Original: "hello" -> Reversed: "olleh"
  Original: "StackUsingLinkedList" -> Reversed: "tsiLdekniLgnisUkcatS"

[Challenge 2] Check Palindrome using Stack:
  Word: "racecar" -> Palindrome: true
  Word: "madam" -> Palindrome: true
  Word: "noon" -> Palindrome: true
  Word: "datastructures" -> Palindrome: false

[Challenge 3] Reverse elements of a Stack using another Stack:
  Before Reversal: 50 -> 40 -> 30 -> 20 -> 10
  After Reversal:  10 -> 20 -> 30 -> 40 -> 50

[Challenge 4] Find middle element using Linked List (Fast & Slow pointer):
  Odd Stack (5 elements):  50 -> 40 -> 30 -> 20 -> 10
  Middle element: 30
  Even Stack (4 elements): 40 -> 30 -> 20 -> 10
  Middle element: 30

==================================================================
                  ALL ASSIGNMENT TESTS PASSED!                    
==================================================================
```

---

## 7. College Viva Questions & Answers

**Q1: What is a Stack and what principle does it follow?**  
*Answer:* A Stack is a linear data structure that follows the LIFO (Last In, First Out) principle, meaning the last element inserted is the first one to be removed.

**Q2: Why use a Linked List to implement a Stack instead of an Array?**  
*Answer:* An array-based stack has a fixed size and can suffer from **Stack Overflow** when the array is full. A linked list implementation is dynamic; memory is allocated as needed on the heap, so it never overflows as long as system memory is available.

**Q3: Where should `push` and `pop` occur in a Singly Linked List for a Stack?**  
*Answer:* At the **head (beginning)** of the linked list (`top`). Both inserting at the head and deleting from the head take $O(1)$ constant time. If we did it at the tail of a singly linked list, `pop` would require $O(n)$ time to find the second-to-last node.

**Q4: What is Stack Underflow?**  
*Answer:* Stack Underflow occurs when an operation like `pop()` or `peek()` is attempted on an empty stack (`top == null`).

**Q5: Can Stack Overflow occur in our Linked List implementation?**  
*Answer:* Standard stack overflow (fixed capacity exhaustion) cannot occur because nodes are created dynamically. It can only occur if the system completely runs out of heap memory (`OutOfMemoryError`).

**Q6: How does the Tortoise and Hare algorithm find the middle element?**  
*Answer:* By having `fast` advance two nodes for every one node `slow` advances, when `fast` reaches the end of the list ($n$ steps), `slow` will have advanced exactly $n/2$ steps, pointing directly to the middle node in $O(n)$ time and $O(1)$ extra space.
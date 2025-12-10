package datastructures;

/**
 * ============================================================================
 * SIMPLE STACK - Last In, First Out (LIFO)
 * ============================================================================
 * Think of a stack of plates:
 * - You add plates on TOP
 * - You remove plates from TOP
 * - You can't remove from bottom without removing all plates above
 * 
 * Operations:
 * - push(): Add to top
 * - pop(): Remove from top
 * - peek(): Look at top without removing
 * 
 * Real-world uses:
 * - Browser back button (last page visited)
 * - Undo function in editors
 * - Function call stack in programming
 * ============================================================================
 */
public class SimpleStack {
    private int[] items;
    private int top;
    private int size;

    // Create a stack with given size
    public SimpleStack(int size) {
        this.size = size;
        this.items = new int[size];
        this.top = -1;  // -1 means empty
    }

    // Check if stack is empty
    public boolean isEmpty() {
        return top == -1;
    }

    // Check if stack is full
    public boolean isFull() {
        return top == size - 1;
    }

    // Add item to top
    public void push(int item) {
        if (isFull()) {
            System.out.println("Stack is full! Cannot push " + item);
            return;
        }
        items[++top] = item;  // Increment top, then add
        System.out.println("Pushed: " + item);
    }

    // Remove and return item from top
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty! Cannot pop");
            return -1;
        }
        int item = items[top--];  // Get item, then decrement top
        System.out.println("Popped: " + item);
        return item;
    }

    // Look at top item without removing
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return -1;
        }
        return items[top];
    }

    // Show all items
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.print("Stack (top to bottom): ");
        for (int i = top; i >= 0; i--) {
            System.out.print(items[i] + " ");
        }
        System.out.println();
    }
}

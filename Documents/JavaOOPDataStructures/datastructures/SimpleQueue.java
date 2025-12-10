package datastructures;

/**
 * ============================================================================
 * SIMPLE QUEUE - First In, First Out (FIFO)
 * ============================================================================
 * Think of a line at a store:
 * - First person in line gets served first
 * - New people join at the BACK
 * - People leave from the FRONT
 * 
 * Operations:
 * - enqueue(): Add to back
 * - dequeue(): Remove from front
 * - peek(): Look at front without removing
 * 
 * Real-world uses:
 * - Printer queue (first print job sent, first printed)
 * - Customer service line
 * - Task scheduling
 * ============================================================================
 */
public class SimpleQueue {
    private int[] items;
    private int front;
    private int rear;
    private int count;
    private int size;

    // Create a queue with given size
    public SimpleQueue(int size) {
        this.size = size;
        this.items = new int[size];
        this.front = 0;
        this.rear = -1;
        this.count = 0;
    }

    // Check if queue is empty
    public boolean isEmpty() {
        return count == 0;
    }

    // Check if queue is full
    public boolean isFull() {
        return count == size;
    }

    // Add item to rear
    public void enqueue(int item) {
        if (isFull()) {
            System.out.println("Queue is full! Cannot enqueue " + item);
            return;
        }
        rear = (rear + 1) % size;  // Circular: wrap around to 0 if needed
        items[rear] = item;
        count++;
        System.out.println("Enqueued: " + item);
    }

    // Remove and return item from front
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty! Cannot dequeue");
            return -1;
        }
        int item = items[front];
        front = (front + 1) % size;  // Circular: wrap around
        count--;
        System.out.println("Dequeued: " + item);
        return item;
    }

    // Look at front item without removing
    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return -1;
        }
        return items[front];
    }

    // Show all items
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.print("Queue (front to rear): ");
        for (int i = 0; i < count; i++) {
            int index = (front + i) % size;
            System.out.print(items[index] + " ");
        }
        System.out.println();
    }
}

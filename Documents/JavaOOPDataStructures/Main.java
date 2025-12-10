import models.*;
import datastructures.*;
import utils.*;
import java.util.Scanner;

/**
 * ============================================================================
 * MAIN PROGRAM - Run this to see everything in action!
 * ============================================================================
 * This demonstrates:
 * 1. OOP Concepts (Inheritance, Encapsulation, Polymorphism, Abstraction)
 * 2. Data Structures (Stack, Queue, Linked List)
 * 3. Sorting Algorithms (Bubble, Selection, Insertion)
 * 4. Searching (Binary Search)
 * ============================================================================
 */
public class Main {
    
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("         JAVA OOP & DATA STRUCTURES - EXAM PREP");
        System.out.println("=".repeat(70));
        
        boolean running = true;
        
        while (running) {
            System.out.println("\n" + "=".repeat(70));
            System.out.println("                        MAIN MENU");
            System.out.println("=".repeat(70));
            System.out.println("1. Demo OOP Concepts");
            System.out.println("2. Demo Stack (LIFO)");
            System.out.println("3. Demo Queue (FIFO)");
            System.out.println("4. Demo Linked List");
            System.out.println("5. Demo Sorting & Searching");
            System.out.println("6. Interactive Student Creator");
            System.out.println("7. Interactive Teacher Creator");
            System.out.println("8. Interactive Stack");
            System.out.println("9. Run All Demos");
            System.out.println("0. Exit");
            System.out.println("=".repeat(70));
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    demoOOP();
                    break;
                case 2:
                    demoStack();
                    break;
                case 3:
                    demoQueue();
                    break;
                case 4:
                    demoLinkedList();
                    break;
                case 5:
                    demoSorting();
                    break;
                case 6:
                    interactiveStudentCreator();
                    break;
                case 7:
                    interactiveTeacherCreator();
                    break;
                case 8:
                    interactiveStack();
                    break;
                case 9:
                    runAllDemos();
                    break;
                case 0:
                    System.out.println("\n" + "=".repeat(70));
                    System.out.println("         Thank you! Good luck on your exam!");
                    System.out.println("=".repeat(70));
                    running = false;
                    break;
                default:
                    System.out.println("\nInvalid choice! Please try again.");
            }
            
            if (running && choice != 0) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    /**
     * Run all demos sequentially
     */
    public static void runAllDemos() {
        demoOOP();
        demoStack();
        demoQueue();
        demoLinkedList();
        demoSorting();
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("         ALL DEMOS COMPLETE!");
        System.out.println("=".repeat(70));
    }

    /**
     * ========================================================================
     * DEMO 1: OOP CONCEPTS
     * ========================================================================
     */
    public static void demoOOP() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMO 1: OOP - Inheritance, Encapsulation, Polymorphism, Abstraction");
        System.out.println("=".repeat(70));

        // Create a Student (Child of Person)
        Student student = new Student("Alice", 20, "Computer Science", 3.8);
        
        // Create a Teacher (Child of Person)
        Teacher teacher = new Teacher("Mr. Smith", 45, "Mathematics", 75000);
        
        System.out.println("\n1. ABSTRACTION:");
        System.out.println("   - Person is abstract (can't create Person objects)");
        System.out.println("   - We create Student and Teacher instead");
        
        System.out.println("\n2. INHERITANCE:");
        System.out.println("   - Student and Teacher inherit from Person");
        System.out.println("   - They both have name and age from Person");
        
        System.out.println("\n3. ENCAPSULATION:");
        System.out.println("   - name and age are PRIVATE");
        System.out.println("   - We use getName() to access: " + student.getName());
        System.out.println("   - We use setAge() to modify:");
        student.setAge(21);
        System.out.println("   - New age: " + student.getAge());
        
        System.out.println("\n4. POLYMORPHISM:");
        System.out.println("   - Same method (showInfo), different behavior:\n");
        student.showInfo();   // Shows GPA
        System.out.println();
        teacher.showInfo();   // Shows salary
    }

    /**
     * ========================================================================
     * DEMO 2: STACK (LIFO)
     * ========================================================================
     */
    public static void demoStack() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMO 2: STACK - Last In, First Out");
        System.out.println("=".repeat(70));
        
        SimpleStack stack = new SimpleStack(5);
        
        System.out.println("\nPushing elements:");
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.display();
        
        System.out.println("\nPeeking (look at top):");
        System.out.println("Top element: " + stack.peek());
        
        System.out.println("\nPopping elements:");
        stack.pop();
        stack.pop();
        stack.display();
    }
    
    /**
     * ========================================================================
     * DEMO 3: QUEUE (FIFO)
     * ========================================================================
     */
    public static void demoQueue() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMO 3: QUEUE - First In, First Out");
        System.out.println("=".repeat(70));
        
        SimpleQueue queue = new SimpleQueue(5);
        
        System.out.println("\nEnqueuing elements:");
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.display();
        
        System.out.println("\nDequeueing elements:");
        queue.dequeue();
        queue.display();
        
        System.out.println("\nAdding more:");
        queue.enqueue(40);
        queue.enqueue(50);
        queue.display();
    }
    
    /**
     * ========================================================================
     * DEMO 4: LINKED LIST
     * ========================================================================
     */
    public static void demoLinkedList() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMO 4: LINKED LIST");
        System.out.println("=".repeat(70));
        
        SimpleLinkedList list = new SimpleLinkedList();
        
        System.out.println("\nAdding elements:");
        list.addFirst(30);
        list.addFirst(20);
        list.addFirst(10);  // List: 10 -> 20 -> 30
        list.display();
        
        list.addLast(40);   // List: 10 -> 20 -> 30 -> 40
        list.display();
        
        System.out.println("\nSearching:");
        System.out.println("Is 20 in list? " + list.search(20));
        System.out.println("Is 100 in list? " + list.search(100));
        
        System.out.println("\nRemoving first:");
        list.removeFirst();
        list.display();
    }

    /**
     * ========================================================================
     * DEMO 5: SORTING & SEARCHING
     * ========================================================================
     */
    public static void demoSorting() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMO 5: SORTING & SEARCHING ALGORITHMS");
        System.out.println("=".repeat(70));
        
        int[] numbers = {64, 34, 25, 12, 22};
        
        // Bubble Sort
        System.out.println("\n1. BUBBLE SORT:");
        int[] arr1 = numbers.clone();
        System.out.print("   Before: ");
        SimpleSorting.printArray(arr1);
        SimpleSorting.bubbleSort(arr1);
        System.out.print("   After:  ");
        SimpleSorting.printArray(arr1);
        
        // Selection Sort
        System.out.println("\n2. SELECTION SORT:");
        int[] arr2 = numbers.clone();
        System.out.print("   Before: ");
        SimpleSorting.printArray(arr2);
        SimpleSorting.selectionSort(arr2);
        System.out.print("   After:  ");
        SimpleSorting.printArray(arr2);
        
        // Insertion Sort
        System.out.println("\n3. INSERTION SORT:");
        int[] arr3 = numbers.clone();
        System.out.print("   Before: ");
        SimpleSorting.printArray(arr3);
        SimpleSorting.insertionSort(arr3);
        System.out.print("   After:  ");
        SimpleSorting.printArray(arr3);
        
        // Binary Search
        System.out.println("\n4. BINARY SEARCH:");
        int[] sorted = {12, 22, 25, 34, 64};
        System.out.print("   Array: ");
        SimpleSorting.printArray(sorted);
        int target = 25;
        int index = SimpleSorting.binarySearch(sorted, target);
        System.out.println("   Searching for " + target + "...");
        if (index != -1) {
            System.out.println("   Found at index: " + index);
        } else {
            System.out.println("   Not found!");
        }
    }
    
    /**
     * ========================================================================
     * INTERACTIVE: CREATE YOUR OWN STUDENT
     * ========================================================================
     */
    public static void interactiveStudentCreator() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("INTERACTIVE: Create Your Own Student");
        System.out.println("=".repeat(70));
        
        System.out.print("\nEnter student name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter student age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        System.out.print("Enter major: ");
        String major = scanner.nextLine();
        
        System.out.print("Enter GPA (0.0-4.0): ");
        double gpa = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        
        Student student = new Student(name, age, major, gpa);
        
        System.out.println("\n✓ Student created successfully!");
        System.out.println("─".repeat(70));
        student.showInfo();
        
        System.out.println("\nDemonstrating Encapsulation:");
        System.out.print("Enter new age: ");
        int newAge = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        student.setAge(newAge);
        System.out.println("Updated age to: " + student.getAge());
    }
    
    /**
     * ========================================================================
     * INTERACTIVE: CREATE YOUR OWN TEACHER
     * ========================================================================
     */
    public static void interactiveTeacherCreator() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("INTERACTIVE: Create Your Own Teacher");
        System.out.println("=".repeat(70));
        
        System.out.print("\nEnter teacher name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter teacher age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        System.out.print("Enter subject: ");
        String subject = scanner.nextLine();
        
        System.out.print("Enter salary: ");
        double salary = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        
        Teacher teacher = new Teacher(name, age, subject, salary);
        
        System.out.println("\n✓ Teacher created successfully!");
        System.out.println("─".repeat(70));
        teacher.showInfo();
    }
    
    /**
     * ========================================================================
     * INTERACTIVE: PLAY WITH STACK
     * ========================================================================
     */
    public static void interactiveStack() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("INTERACTIVE: Stack Operations (LIFO)");
        System.out.println("=".repeat(70));
        
        System.out.print("\nEnter stack size: ");
        int size = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        SimpleStack stack = new SimpleStack(size);
        boolean stackRunning = true;
        
        while (stackRunning) {
            System.out.println("\n" + "─".repeat(70));
            System.out.println("Stack Menu:");
            System.out.println("1. Push (add element)");
            System.out.println("2. Pop (remove element)");
            System.out.println("3. Peek (view top)");
            System.out.println("4. Display stack");
            System.out.println("5. Check if empty");
            System.out.println("6. Check if full");
            System.out.println("0. Back to main menu");
            System.out.println("─".repeat(70));
            System.out.print("Your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    System.out.print("Enter value to push: ");
                    int value = scanner.nextInt();
                    scanner.nextLine();
                    stack.push(value);
                    break;
                case 2:
                    stack.pop();
                    break;
                case 3:
                    int top = stack.peek();
                    if (top != -1) {
                        System.out.println("Top element: " + top);
                    }
                    break;
                case 4:
                    stack.display();
                    break;
                case 5:
                    System.out.println("Is empty? " + stack.isEmpty());
                    break;
                case 6:
                    System.out.println("Is full? " + stack.isFull());
                    break;
                case 0:
                    stackRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

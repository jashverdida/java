# Java OOP & Data Structures - Exam Prep Guide

## 📚 What's Inside This Project

This project contains **simple, easy-to-understand** Java code covering:
- **OOP Concepts**: Inheritance, Encapsulation, Polymorphism, Abstraction
- **Data Structures**: Stack, Queue, Linked List
- **Algorithms**: Bubble Sort, Selection Sort, Insertion Sort, Binary Search

All code is heavily commented to help you learn!

---

## 📁 Project Structure

```
JavaOOPDataStructures/
│
├── models/                      # OOP Classes
│   ├── Person.java              # Abstract parent class
│   ├── Student.java             # Child class (inherits Person)
│   └── Teacher.java             # Child class (inherits Person)
│
├── datastructures/              # Data Structure Implementations
│   ├── SimpleStack.java         # Stack (LIFO)
│   ├── SimpleQueue.java         # Queue (FIFO)
│   └── SimpleLinkedList.java   # Linked List
│
├── utils/                       # Algorithms
│   └── SimpleSorting.java      # Sorting & Searching
│
└── Main.java                   # Run this to see everything!
```

---

## 🚀 How to Run

### Option 1: Using Terminal
```bash
# Navigate to the project folder
cd C:\Users\Jash\Documents\JavaOOPDataStructures

# Compile all files
javac Main.java

# Run the program
java Main
```

### Option 2: Using VS Code
1. Open the `JavaOOPDataStructures` folder in VS Code
2. Open `Main.java`
3. Press `F5` or click "Run" button

---

## 📖 OOP Concepts Explained

### 1. **ENCAPSULATION** 🔒
**What**: Hiding data by making variables `private` and providing `public` methods to access them.

**Why**: Protects data from being changed incorrectly.

**Example**:
```java
public class Person {
    private String name;  // Hidden from outside
    
    public String getName() {  // Safe way to read
        return name;
    }
    
    public void setName(String name) {  // Safe way to modify
        this.name = name;
    }
}
```

**Real-world analogy**: Like an ATM - you can't directly access the bank's money, you use buttons (methods) to interact safely.

---

### 2. **INHERITANCE** 👨‍👩‍👧‍👦
**What**: A class inheriting properties and methods from another class.

**Why**: Reuse code instead of repeating it.

**Example**:
```java
// Parent class
public abstract class Person {
    private String name;
    private int age;
    // ... methods ...
}

// Child class
public class Student extends Person {
    private double gpa;
    // Student has: name, age (from Person) + gpa (its own)
}
```

**Keywords**:
- `extends` - means "inherits from"
- `super()` - calls parent's constructor

**Real-world analogy**: You inherit traits from your parents (eye color, height), but you also have your own unique traits.

---

### 3. **POLYMORPHISM** 🎭
**What**: Same method name, different behavior in different classes.

**Why**: Makes code flexible and easier to extend.

**Example**:
```java
// Both Student and Teacher have showInfo()
// But they display different information

Student s = new Student(...);
s.showInfo();  // Shows GPA

Teacher t = new Teacher(...);
t.showInfo();  // Shows salary
```

**Real-world analogy**: A "play" button works differently on a music player vs. video player, but they both "play".

---

### 4. **ABSTRACTION** 🎨
**What**: Creating a blueprint class that can't be instantiated directly.

**Why**: Forces child classes to implement certain methods, ensures consistency.

**Example**:
```java
public abstract class Person {
    // Abstract method - no body
    public abstract void showInfo();
}

// ERROR: Can't do this!
Person p = new Person();  ❌

// OK: Create specific type
Student s = new Student();  ✅
```

**Keywords**:
- `abstract class` - can't create objects from it
- `abstract method` - must be implemented by children

**Real-world analogy**: A blueprint for a house. You can't live in a blueprint, but you can build actual houses from it.

---

## 📊 Data Structures Explained

### 1. **STACK** (LIFO - Last In, First Out) 🥞

**Visual**:
```
    [30]  ← top (most recent)
    [20]
    [10]  ← bottom (first added)
```

**Operations**:
- `push(item)` - Add to top
- `pop()` - Remove from top
- `peek()` - Look at top

**Real-world examples**:
- Stack of plates
- Browser back button
- Undo function

**When to use**:
- When you need to reverse something
- When you need to track history
- When most recent item is most important

---

### 2. **QUEUE** (FIFO - First In, First Out) 🚶‍♂️🚶‍♀️

**Visual**:
```
Front → [10] [20] [30] ← Rear
        ↑              ↑
    Remove here    Add here
```

**Operations**:
- `enqueue(item)` - Add to rear
- `dequeue()` - Remove from front
- `peek()` - Look at front

**Real-world examples**:
- Line at a store
- Printer queue
- Customer service

**When to use**:
- When order matters (first come, first served)
- Task scheduling
- Processing requests in order

---

### 3. **LINKED LIST** 🔗

**Visual**:
```
[10|•] → [20|•] → [30|•] → null
 data next  data next  data next
```

**Operations**:
- `addFirst(item)` - Add at beginning
- `addLast(item)` - Add at end
- `removeFirst()` - Remove first
- `search(item)` - Find item

**vs. Array**:
| Feature | Array | Linked List |
|---------|-------|-------------|
| Size | Fixed | Dynamic |
| Access | Fast (by index) | Slow (must traverse) |
| Insert/Delete | Slow (shift elements) | Fast (change pointers) |
| Memory | Continuous | Scattered |

**When to use**:
- When size changes frequently
- When inserting/deleting in middle often
- When you don't need random access

---

## 🔄 Sorting Algorithms Explained

### Comparison Table

| Algorithm | Time Complexity | When to Use |
|-----------|----------------|-------------|
| Bubble Sort | O(n²) | Small arrays, learning |
| Selection Sort | O(n²) | Small arrays, few swaps needed |
| Insertion Sort | O(n²) | Small/nearly sorted arrays |
| Binary Search | O(log n) | **Must have sorted array** |

---

### 1. **BUBBLE SORT** 🫧

**How it works**: Compare adjacent elements and swap if wrong order.

**Visual**:
```
[5, 2, 8, 1]
[2, 5, 1, 8]  ← 8 bubbled to end
[2, 1, 5, 8]  ← 5 bubbled
[1, 2, 5, 8]  ← Sorted!
```

**Code Pattern**:
```java
for (int i = 0; i < n - 1; i++) {
    for (int j = 0; j < n - i - 1; j++) {
        if (arr[j] > arr[j + 1]) {
            swap(arr[j], arr[j + 1]);
        }
    }
}
```

**Pros**: Simple to understand
**Cons**: Very slow for large arrays

---

### 2. **SELECTION SORT** 🎯

**How it works**: Find minimum, put it at beginning, repeat.

**Visual**:
```
[5, 2, 8, 1]
[1, 2, 8, 5]  ← Found min (1), swapped with first
[1, 2, 8, 5]  ← Found min (2), already in place
[1, 2, 5, 8]  ← Found min (5), swapped
```

**Code Pattern**:
```java
for (int i = 0; i < n - 1; i++) {
    int minIndex = i;
    for (int j = i + 1; j < n; j++) {
        if (arr[j] < arr[minIndex]) {
            minIndex = j;
        }
    }
    swap(arr[i], arr[minIndex]);
}
```

**Pros**: Fewer swaps than bubble sort
**Cons**: Still slow for large arrays

---

### 3. **INSERTION SORT** 🃏

**How it works**: Build sorted array one item at a time (like sorting cards).

**Visual**:
```
[5, 2, 8, 1]
[2, 5, 8, 1]  ← Insert 2 in correct position
[2, 5, 8, 1]  ← 8 already in correct place
[1, 2, 5, 8]  ← Insert 1 at beginning
```

**Code Pattern**:
```java
for (int i = 1; i < n; i++) {
    int key = arr[i];
    int j = i - 1;
    while (j >= 0 && arr[j] > key) {
        arr[j + 1] = arr[j];
        j--;
    }
    arr[j + 1] = key;
}
```

**Pros**: Fast for small/nearly sorted arrays
**Cons**: Slow for large random arrays

---

### 4. **BINARY SEARCH** 🔍

**IMPORTANT**: Array MUST be sorted first!

**How it works**: Keep dividing array in half.

**Visual**: Search for 7 in [1, 3, 5, 7, 9, 11, 13]
```
Step 1: Check middle (7) → Found! ✓
```

Search for 9:
```
Step 1: Check middle (7), 9 > 7 → Search right [9, 11, 13]
Step 2: Check middle (11), 9 < 11 → Search left [9]
Step 3: Check middle (9) → Found! ✓
```

**Code Pattern**:
```java
int left = 0, right = arr.length - 1;
while (left <= right) {
    int mid = left + (right - left) / 2;
    if (arr[mid] == target) return mid;  // Found!
    if (arr[mid] < target) left = mid + 1;  // Search right
    else right = mid - 1;  // Search left
}
return -1;  // Not found
```

**Pros**: VERY fast (log n)
**Cons**: Array must be sorted

---

## 💡 Key Concepts for Your Exam

### OOP Principles
1. **Encapsulation**: Private variables + public getters/setters
2. **Inheritance**: `extends` keyword, `super()` for parent
3. **Polymorphism**: Same method, different behavior
4. **Abstraction**: `abstract` classes can't be instantiated

### Data Structure Operations
| Structure | Add | Remove | Access |
|-----------|-----|--------|--------|
| Stack | push() | pop() | peek() |
| Queue | enqueue() | dequeue() | peek() |
| Linked List | addFirst/Last() | removeFirst() | search() |

### Time Complexity
- **O(1)**: Constant - Same time regardless of size
- **O(n)**: Linear - Time grows with size
- **O(n²)**: Quadratic - Slow for large data
- **O(log n)**: Logarithmic - Very fast (binary search)

---

## 🎯 Quick Study Tips

### Before Your Exam:
1. ✅ Run `Main.java` and understand each output
2. ✅ Read all comments in the code files
3. ✅ Try modifying the code and see what happens
4. ✅ Practice writing sorting algorithms from memory
5. ✅ Draw diagrams of Stack, Queue, Linked List

### Common Exam Questions:
- "Explain the difference between Stack and Queue"
- "What is the time complexity of bubble sort?"
- "Why use abstraction?"
- "Draw a linked list after these operations..."
- "Write code for [sorting algorithm]"

### Remember:
- **Stack**: Last In, First Out (plates)
- **Queue**: First In, First Out (line at store)
- **Encapsulation**: Hide data, use methods
- **Inheritance**: Reuse code from parent
- **Polymorphism**: Same method name, different behavior

---

## 📝 Practice Exercises

### Easy:
1. Create a new class `Administrator` that extends `Person`
2. Add a new method to Stack: `size()`
3. Modify bubble sort to sort in descending order

### Medium:
4. Implement a method in LinkedList to find middle element
5. Use Stack to check if parentheses are balanced: `((()))` ✓, `(()` ✗
6. Write a program to sort Student objects by GPA

### Hard:
7. Implement a priority queue
8. Use two stacks to implement a queue
9. Write merge sort algorithm

---

## 🐛 Common Mistakes to Avoid

1. **Forgetting `super()` in child constructor**
   ```java
   // WRONG
   public Student(String name, int age) {
       this.gpa = gpa;  // Error! name/age not set
   }
   
   // CORRECT
   public Student(String name, int age) {
       super(name, age);  // Call parent constructor
       this.gpa = gpa;
   }
   ```

2. **Trying to create abstract class objects**
   ```java
   Person p = new Person();  // ERROR!
   ```

3. **Binary search on unsorted array**
   ```java
   int[] arr = {5, 2, 8, 1};
   binarySearch(arr, 2);  // WRONG! Sort first!
   ```

4. **Stack overflow (pushing too many items)**
   ```java
   Stack stack = new Stack(5);
   for (int i = 0; i < 10; i++) {
       stack.push(i);  // Error after 5!
   }
   ```

---

## 📞 Need Help?

- Read the comments in each `.java` file
- Run `Main.java` to see examples
- Try breaking the code to understand what each part does
- Draw diagrams to visualize data structures

---

## ✅ Checklist Before Exam

- [ ] I can explain encapsulation with an example
- [ ] I can explain inheritance with an example
- [ ] I can explain polymorphism with an example
- [ ] I can explain abstraction with an example
- [ ] I understand Stack (LIFO) operations
- [ ] I understand Queue (FIFO) operations
- [ ] I understand Linked List structure
- [ ] I can write bubble sort from memory
- [ ] I can write binary search from memory
- [ ] I understand time complexity (O notation)

---

**Good luck on your exam! 🍀**

*Remember: Understanding is better than memorizing. Try to understand WHY, not just HOW.*

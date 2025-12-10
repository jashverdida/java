# QUICK START GUIDE

## 🚀 How to Run This Project

### Step 1: Open Terminal in VS Code
Press `` Ctrl + ` `` (backtick key)

### Step 2: Navigate to Project Folder
```bash
cd C:\Users\Jash\Documents\JavaOOPDataStructures
```

### Step 3: Compile
```bash
javac Main.java
```

### Step 4: Run
```bash
java Main
```

---

## 📂 What Each File Does

### Main Files:
- **Main.java** - Run this to see everything! Demonstrates all concepts
- **README.md** - Complete study guide with explanations

### OOP Classes (models folder):
- **Person.java** - Abstract parent class (encapsulation + abstraction)
- **Student.java** - Child class (inheritance + polymorphism)
- **Teacher.java** - Another child class (inheritance + polymorphism)

### Data Structures (datastructures folder):
- **SimpleStack.java** - Stack implementation (LIFO)
- **SimpleQueue.java** - Queue implementation (FIFO)
- **SimpleLinkedList.java** - Linked list implementation

### Algorithms (utils folder):
- **SimpleSorting.java** - Sorting algorithms (bubble, selection, insertion, binary search)

### Study Guides:
- **OOP_CONCEPTS.md** - Detailed OOP explanations
- **DATA_STRUCTURES.md** - Detailed data structure explanations

---

## 📖 Study Plan

### Day 1: OOP Concepts
1. Read **OOP_CONCEPTS.md**
2. Study **Person.java**, **Student.java**, **Teacher.java**
3. Run Main.java and observe OOP demo
4. Try: Create a new class that extends Person

### Day 2: Data Structures
1. Read **DATA_STRUCTURES.md**
2. Study **SimpleStack.java**, **SimpleQueue.java**, **SimpleLinkedList.java**
3. Run Main.java and observe data structure demos
4. Try: Add your own numbers to stack/queue

### Day 3: Algorithms
1. Study **SimpleSorting.java**
2. Practice drawing how each sort works on paper
3. Memorize time complexities
4. Try: Sort your own array

### Day 4: Review & Practice
1. Read **README.md** completely
2. Do practice exercises
3. Write code from memory
4. Test yourself with common exam questions

---

## 🎯 Most Important Things to Remember

### OOP (4 Concepts):
1. **Encapsulation** = Private variables + public getters/setters
2. **Inheritance** = Child extends Parent (reuse code)
3. **Polymorphism** = Same method, different behavior
4. **Abstraction** = Abstract classes can't be instantiated

### Data Structures (3 Types):
1. **Stack** = LIFO (Last In, First Out) - like plates
2. **Queue** = FIFO (First In, First Out) - like a line
3. **Linked List** = Chain of nodes with pointers

### Algorithms (4 Important):
1. **Bubble Sort** = Compare adjacent, swap - O(n²)
2. **Selection Sort** = Find min, put at beginning - O(n²)
3. **Insertion Sort** = Build sorted array one by one - O(n²)
4. **Binary Search** = Divide in half - O(log n) - **needs sorted array!**

---

## 🐛 Troubleshooting

### "javac is not recognized"
Java is not in your PATH. Restart VS Code or run:
```bash
$env:PATH = [System.Environment]::GetEnvironmentVariable("Path","User") + ";" + [System.Environment]::GetEnvironmentVariable("Path","Machine")
```

### "cannot find symbol"
Make sure you're in the right directory:
```bash
cd C:\Users\Jash\Documents\JavaOOPDataStructures
```

### Compilation errors
Delete all .class files and recompile:
```bash
Remove-Item *.class -Recurse
javac Main.java
```

---

## ✅ Pre-Exam Checklist

### Can you explain without looking?
- [ ] What is encapsulation?
- [ ] What is inheritance?
- [ ] What is polymorphism?
- [ ] What is abstraction?
- [ ] Difference between Stack and Queue?
- [ ] When to use Linked List vs Array?

### Can you write from memory?
- [ ] Bubble sort algorithm
- [ ] Binary search algorithm
- [ ] Basic Stack operations
- [ ] Basic Queue operations

### Can you draw?
- [ ] Stack with 3 elements
- [ ] Queue with 4 elements
- [ ] Linked List with 5 nodes
- [ ] How bubble sort works step by step

---

## 💡 Quick Tips

### For OOP Questions:
- Always mention the 4 concepts: Encapsulation, Inheritance, Polymorphism, Abstraction
- Give real-world examples
- Draw class diagrams if asked

### For Data Structure Questions:
- Mention time complexity
- Draw visual representation
- Explain with real-world analogy

### For Algorithm Questions:
- Write clean, commented code
- Mention time complexity
- Show step-by-step example

---

## 📞 Last-Minute Review

### 5 Minutes Before Exam:
1. **OOP**: Encapsulation (private+getters), Inheritance (extends), Polymorphism (@Override), Abstraction (abstract)
2. **Stack**: LIFO, push/pop, O(1)
3. **Queue**: FIFO, enqueue/dequeue, O(1)
4. **Sorts**: Bubble O(n²), Selection O(n²), Insertion O(n²)
5. **Search**: Binary O(log n) but needs sorted array!

### Deep Breath!
- You've got this! 
- The code runs perfectly
- All concepts are explained
- Just stay calm and think clearly

---

**Good luck! 🍀 You're well prepared!**

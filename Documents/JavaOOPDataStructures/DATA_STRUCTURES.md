# DATA STRUCTURES - Quick Reference

## WHAT ARE DATA STRUCTURES?

Data structures are ways to organize and store data in a computer so it can be used efficiently.

Think of them like different types of containers:
- Array = Fixed-size box
- Stack = Stack of plates
- Queue = Line at a store
- Linked List = Chain of connected items

---

## 1. STACK (LIFO) 🥞

### Definition
**LIFO** = Last In, First Out
The last item you add is the first one you remove.

### Visual Representation
```
    TOP
    ↓
   [30]  ← Added last, removed first
   [20]
   [10]  ← Added first, removed last
```

### Operations
| Operation | What it does | Time |
|-----------|--------------|------|
| `push(item)` | Add to top | O(1) |
| `pop()` | Remove from top | O(1) |
| `peek()` | Look at top (don't remove) | O(1) |
| `isEmpty()` | Check if empty | O(1) |

### Code Example
```java
Stack stack = new Stack(5);
stack.push(10);  // [10]
stack.push(20);  // [10, 20]
stack.push(30);  // [10, 20, 30]

int top = stack.peek();  // 30 (still in stack)
int removed = stack.pop();  // 30 (removed from stack)
// Stack is now: [10, 20]
```

### Real-World Examples
- **Undo function**: Last action you did is first to undo
- **Browser back button**: Last page visited is first to go back to
- **Stack of plates**: Take from top, add to top
- **Function calls in programming**: Last function called finishes first

### When to Use Stack
- Need to reverse something
- Need to track history (undo/redo)
- Need to go back to previous state
- Most recent item is most important

### Common Operations Pattern
```java
// Check if empty before operations
if (!stack.isEmpty()) {
    int item = stack.pop();
}

// Process all items
while (!stack.isEmpty()) {
    System.out.println(stack.pop());
}
```

---

## 2. QUEUE (FIFO) 🚶‍♂️🚶‍♀️

### Definition
**FIFO** = First In, First Out
The first item you add is the first one you remove.

### Visual Representation
```
Front                     Rear
  ↓                        ↓
[10] → [20] → [30] → [40]
 ↑                        ↑
Remove here           Add here
```

### Operations
| Operation | What it does | Time |
|-----------|--------------|------|
| `enqueue(item)` | Add to rear | O(1) |
| `dequeue()` | Remove from front | O(1) |
| `peek()` | Look at front (don't remove) | O(1) |
| `isEmpty()` | Check if empty | O(1) |

### Code Example
```java
Queue queue = new Queue(5);
queue.enqueue(10);  // [10]
queue.enqueue(20);  // [10, 20]
queue.enqueue(30);  // [10, 20, 30]

int front = queue.peek();  // 10 (still in queue)
int removed = queue.dequeue();  // 10 (removed)
// Queue is now: [20, 30]
```

### Real-World Examples
- **Line at store**: First person in line is served first
- **Printer queue**: First document sent prints first
- **Customer service**: First caller gets answered first
- **Task scheduling**: First task submitted runs first

### When to Use Queue
- Order matters (first come, first served)
- Processing tasks in order
- Breadth-first search in graphs
- Handling requests sequentially

### Common Operations Pattern
```java
// Check if empty before operations
if (!queue.isEmpty()) {
    int item = queue.dequeue();
}

// Process all items in order
while (!queue.isEmpty()) {
    System.out.println(queue.dequeue());
}
```

---

## 3. LINKED LIST 🔗

### Definition
A collection of nodes where each node contains:
1. **Data**: The actual value
2. **Next**: Pointer to the next node

### Visual Representation
```
Head
 ↓
[10|•] → [20|•] → [30|•] → null
 data     data     data
 next     next     next
```

### Types
1. **Singly Linked List**: Each node points to next
2. **Doubly Linked List**: Each node points to next AND previous
3. **Circular Linked List**: Last node points back to first

### Operations
| Operation | What it does | Time |
|-----------|--------------|------|
| `addFirst(item)` | Add at beginning | O(1) |
| `addLast(item)` | Add at end | O(n) |
| `removeFirst()` | Remove first node | O(1) |
| `search(item)` | Find item | O(n) |

### Code Example
```java
LinkedList list = new LinkedList();
list.addFirst(30);  // [30]
list.addFirst(20);  // [20 → 30]
list.addFirst(10);  // [10 → 20 → 30]

list.addLast(40);   // [10 → 20 → 30 → 40]
list.removeFirst(); // [20 → 30 → 40]

boolean found = list.search(30);  // true
```

### Array vs Linked List
| Feature | Array | Linked List |
|---------|-------|-------------|
| **Size** | Fixed | Dynamic |
| **Access by index** | O(1) Fast | O(n) Slow |
| **Insert at beginning** | O(n) Slow | O(1) Fast |
| **Delete at beginning** | O(n) Slow | O(1) Fast |
| **Memory** | Continuous block | Scattered |
| **Memory overhead** | None | Extra (pointers) |

### When to Use Linked List
- Size changes frequently
- Lots of insertions/deletions at beginning
- Don't need random access by index
- Memory is scattered (not continuous)

### When to Use Array Instead
- Size is fixed or rarely changes
- Need fast access by index
- Few insertions/deletions
- Want continuous memory

### Common Operations Pattern
```java
// Traversing the list
Node current = head;
while (current != null) {
    System.out.println(current.data);
    current = current.next;
}

// Searching
Node current = head;
while (current != null) {
    if (current.data == target) {
        return true;  // Found!
    }
    current = current.next;
}
return false;  // Not found
```

---

## COMPARISON TABLE

| Data Structure | Add | Remove | Access | Order | Use When |
|----------------|-----|--------|--------|-------|----------|
| **Stack** | Top (push) | Top (pop) | Top only | LIFO | Need to reverse, undo |
| **Queue** | Rear (enqueue) | Front (dequeue) | Front only | FIFO | First come first served |
| **Linked List** | Any position | Any position | Sequential | Insertion order | Dynamic size, frequent insert/delete |
| **Array** | End | End | By index | Index order | Fixed size, fast access |

---

## TIME COMPLEXITY SUMMARY

### Stack
- Push: **O(1)** - Just add to top
- Pop: **O(1)** - Just remove from top
- Peek: **O(1)** - Just look at top

### Queue
- Enqueue: **O(1)** - Just add to rear
- Dequeue: **O(1)** - Just remove from front
- Peek: **O(1)** - Just look at front

### Linked List
- Add at beginning: **O(1)** - Just change head
- Add at end: **O(n)** - Must traverse to find end
- Remove from beginning: **O(1)** - Just change head
- Search: **O(n)** - Must check each node

---

## EXAM TIPS

### Common Questions:

1. **"What's the difference between Stack and Queue?"**
   - Stack: LIFO (last in, first out) - like plates
   - Queue: FIFO (first in, first out) - like a line

2. **"When would you use a Linked List instead of an Array?"**
   - When size changes frequently
   - When you insert/delete at beginning often
   - When you don't need random access

3. **"How do you reverse a string using a Stack?"**
   ```java
   String text = "HELLO";
   Stack stack = new Stack();
   for (char c : text.toCharArray()) {
       stack.push(c);
   }
   while (!stack.isEmpty()) {
       System.out.print(stack.pop());  // OLLEH
   }
   ```

4. **"Draw a Linked List after these operations..."**
   - Start with empty: null
   - addFirst(10): [10] → null
   - addFirst(20): [20] → [10] → null
   - addLast(30): [20] → [10] → [30] → null

### Remember:
- **Stack** = LIFO = Plates = Last added, first removed
- **Queue** = FIFO = Line = First added, first removed
- **Linked List** = Chain of nodes with pointers
- All have **O(1)** operations except linked list search

### Quick Mental Test:
```
If I want to...
- Undo last action → Use STACK
- Process tasks in order → Use QUEUE
- Dynamically grow/shrink → Use LINKED LIST
- Access by index quickly → Use ARRAY
```

---

## PRACTICE PROBLEMS

### Easy:
1. Implement a method to check if a stack is empty
2. Write code to add 5 items to a queue
3. Draw a linked list with 4 nodes

### Medium:
4. Reverse a string using a stack
5. Check if parentheses are balanced: `(()())` ✓, `(()`  ✗
6. Find the middle element of a linked list

### Hard:
7. Implement a queue using two stacks
8. Detect if a linked list has a cycle
9. Implement a stack that returns the minimum element in O(1)

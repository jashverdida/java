# OOP CONCEPTS - Quick Reference

## 1. ENCAPSULATION 🔒

### Definition
Making variables PRIVATE and providing PUBLIC methods to access them.

### Why Use It?
- Protect data from incorrect changes
- Control how data is accessed
- Easy to add validation

### Code Example
```java
public class BankAccount {
    // Private - hidden from outside
    private double balance;
    
    // Public getter - safe read access
    public double getBalance() {
        return balance;
    }
    
    // Public setter - controlled write access with validation
    public void deposit(double amount) {
        if (amount > 0) {  // Validation
            balance += amount;
        }
    }
}
```

### Real-World Analogy
Think of an ATM machine:
- You can't directly grab money from the vault (private)
- You use buttons and screen (public methods) to interact
- The ATM validates your PIN before allowing access

### Key Points for Exam
- Variables should be `private`
- Methods to access them should be `public`
- Setters can include validation logic
- Protects data integrity

---

## 2. INHERITANCE 👨‍👩‍👧‍👦

### Definition
A class (child) inheriting properties and methods from another class (parent).

### Why Use It?
- Reuse code instead of copying
- Create hierarchies (Animal → Dog, Cat)
- Easier to maintain

### Code Example
```java
// PARENT CLASS
public class Animal {
    private String name;
    
    public Animal(String name) {
        this.name = name;
    }
    
    public void eat() {
        System.out.println(name + " is eating");
    }
}

// CHILD CLASS
public class Dog extends Animal {
    private String breed;
    
    public Dog(String name, String breed) {
        super(name);  // Call parent constructor
        this.breed = breed;
    }
    
    // Dog has: name (from Animal) + breed (its own)
    // Dog can: eat() (from Animal) + bark() (its own)
    
    public void bark() {
        System.out.println("Woof!");
    }
}
```

### Keywords to Remember
- `extends` - means "inherits from"
- `super()` - calls parent's constructor
- `super.methodName()` - calls parent's method

### Real-World Analogy
You inherit traits from your parents (eye color, height), but you also have your own unique traits (your own hobbies, skills).

### Key Points for Exam
- Child class gets ALL non-private members from parent
- Use `extends` keyword
- Must call `super()` in child constructor
- Child can add its own variables and methods
- Child can override parent's methods

---

## 3. POLYMORPHISM 🎭

### Definition
Same method name, different behavior in different classes.

### Why Use It?
- Makes code flexible
- Easy to add new types later
- Cleaner code

### Code Example
```java
// Parent
public abstract class Shape {
    public abstract void draw();  // No body - children must implement
}

// Child 1
public class Circle extends Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a circle ○");
    }
}

// Child 2
public class Square extends Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a square □");
    }
}

// Using polymorphism
Shape s1 = new Circle();
Shape s2 = new Square();

s1.draw();  // Output: Drawing a circle ○
s2.draw();  // Output: Drawing a square □
```

### Types of Polymorphism
1. **Compile-time (Method Overloading)**
   - Same method name, different parameters
   ```java
   public void print(int x) { }
   public void print(String x) { }
   ```

2. **Runtime (Method Overriding)**
   - Same method signature, different implementation
   ```java
   @Override
   public void draw() { }
   ```

### Real-World Analogy
A "play" button:
- On a music player → plays music
- On a video player → plays video
- Same button, different behavior

### Key Points for Exam
- Use `@Override` annotation
- Method signature must match exactly
- Enables treating different objects uniformly
- The actual method called is determined at runtime

---

## 4. ABSTRACTION 🎨

### Definition
Creating a blueprint class that CANNOT be instantiated directly.

### Why Use It?
- Force children to implement certain methods
- Create common interface for related classes
- Hide implementation details

### Code Example
```java
// ABSTRACT CLASS
public abstract class Vehicle {
    private String brand;
    
    public Vehicle(String brand) {
        this.brand = brand;
    }
    
    // Regular method (with body)
    public String getBrand() {
        return brand;
    }
    
    // Abstract method (no body - children MUST implement)
    public abstract void start();
}

// CONCRETE CLASS
public class Car extends Vehicle {
    public Car(String brand) {
        super(brand);
    }
    
    // MUST implement this
    @Override
    public void start() {
        System.out.println("Car engine starts: Vroom!");
    }
}

// USAGE
Vehicle v1 = new Vehicle("Toyota");  // ❌ ERROR! Can't instantiate abstract class
Vehicle v2 = new Car("Toyota");      // ✅ OK! Can create concrete child
v2.start();  // Output: Car engine starts: Vroom!
```

### Abstract vs Interface
| Abstract Class | Interface |
|---------------|-----------|
| Can have constructors | No constructors |
| Can have regular methods | Only abstract methods (Java 7) |
| Can have variables | Only constants |
| Use `extends` | Use `implements` |
| Single inheritance | Multiple inheritance |

### Real-World Analogy
A blueprint for a house:
- You can't live in a blueprint
- But you can build actual houses from it
- The blueprint defines what must exist (rooms, doors)
- Each house can implement details differently

### Key Points for Exam
- Use `abstract` keyword for class and methods
- Cannot create objects: `new AbstractClass()` ❌
- Can have both abstract and regular methods
- Children MUST implement all abstract methods
- Can have constructors (called by children via `super()`)

---

## COMPARISON TABLE

| Concept | Purpose | Keyword | Example |
|---------|---------|---------|---------|
| **Encapsulation** | Hide data | `private`, `public` | Private variables + public getters/setters |
| **Inheritance** | Reuse code | `extends`, `super` | Dog extends Animal |
| **Polymorphism** | Same method, different behavior | `@Override` | draw() in Circle vs Square |
| **Abstraction** | Force implementation | `abstract` | abstract class Vehicle |

---

## EXAM TIPS

### Common Questions:
1. "What is the difference between encapsulation and abstraction?"
   - **Encapsulation**: Hiding data (HOW)
   - **Abstraction**: Hiding complexity (WHAT)

2. "Can you instantiate an abstract class?"
   - **NO!** You must create a concrete child class.

3. "What's the difference between overriding and overloading?"
   - **Overriding**: Same signature, different class (polymorphism)
   - **Overloading**: Same name, different parameters (same class)

4. "Why use inheritance?"
   - Code reuse, avoid duplication, easier maintenance

### Remember:
- **Encapsulation** = Data hiding (private + getters/setters)
- **Inheritance** = Code reuse (extends)
- **Polymorphism** = Same interface, different behavior (@Override)
- **Abstraction** = Force implementation (abstract)

### Quick Test:
```java
// Is this encapsulation, inheritance, or polymorphism?

// 1. This is ENCAPSULATION
private int age;
public int getAge() { return age; }

// 2. This is INHERITANCE
public class Student extends Person { }

// 3. This is POLYMORPHISM
@Override
public void display() { }

// 4. This is ABSTRACTION
public abstract class Shape { }
```

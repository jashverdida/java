package models;

/**
 * ============================================================================
 * CONCEPT: ENCAPSULATION
 * ============================================================================
 * Making variables PRIVATE and providing PUBLIC methods to access them.
 * This protects data from being changed incorrectly.
 * 
 * Example: 
 * - name is private → can't access directly from outside
 * - getName() is public → safe way to read name
 * - setName() is public → safe way to change name (with validation)
 * 
 * ============================================================================
 * CONCEPT: ABSTRACT CLASS
 * ============================================================================
 * A class that CANNOT be instantiated directly.
 * Used as a BLUEPRINT for other classes.
 * 
 * Rules:
 * 1. Use 'abstract' keyword
 * 2. Can have abstract methods (no body - must be implemented by children)
 * 3. Can have regular methods (with body)
 * 4. Cannot create objects: Person p = new Person() ← ERROR!
 * 5. Must create Student or Teacher: Student s = new Student() ← OK!
 * 
 * Why use abstract?
 * - When you want to share common code between classes
 * - When you want to force children to implement certain methods
 * ============================================================================
 */
public abstract class Person {
    // ENCAPSULATION: Private variables (hidden from outside)
    private String name;
    private int age;

    // Constructor - called when creating Student or Teacher
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // ENCAPSULATION: Public getters (read-only access)
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // ENCAPSULATION: Public setters (controlled write access)
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age > 0) {  // Simple validation
            this.age = age;
        }
    }

    // ABSTRACT METHOD: Children MUST implement this
    // No body here - just declaration
    public abstract void showInfo();
}

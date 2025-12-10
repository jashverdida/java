package models;

/**
 * ============================================================================
 * CONCEPT: INHERITANCE
 * ============================================================================
 * Student INHERITS from Person (Student is a child, Person is parent)
 * 
 * What does 'extends' mean?
 * - Student gets all variables and methods from Person
 * - Student has: name, age (from Person) + gpa, major (its own)
 * - Student can use: getName(), getAge() (inherited from Person)
 * 
 * Benefits:
 * - Reuse code (don't repeat name/age in every class)
 * - Easy to maintain
 * ============================================================================
 * CONCEPT: POLYMORPHISM
 * ============================================================================
 * Same method name, different behavior in different classes
 * 
 * Example: showInfo() works differently for Student vs Teacher
 * - Student.showInfo() → shows GPA
 * - Teacher.showInfo() → shows salary
 * ============================================================================
 */
public class Student extends Person {
    // Student's own variables
    private double gpa;
    private String major;

    // Constructor
    public Student(String name, int age, String major, double gpa) {
        // Call parent (Person) constructor using super()
        super(name, age);  // This sets name and age in Person class
        
        // Set student-specific variables
        this.major = major;
        this.gpa = gpa;
    }

    // Getters
    public double getGpa() {
        return gpa;
    }

    public String getMajor() {
        return major;
    }

    // Setters
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    // POLYMORPHISM: Implementing abstract method from Person
    // @Override means: "I'm replacing the parent's method"
    @Override
    public void showInfo() {
        System.out.println("--- STUDENT INFO ---");
        System.out.println("Name: " + getName());     // Inherited from Person
        System.out.println("Age: " + getAge());       // Inherited from Person
        System.out.println("Major: " + major);
        System.out.println("GPA: " + gpa);
        System.out.println("--------------------");
    }
}

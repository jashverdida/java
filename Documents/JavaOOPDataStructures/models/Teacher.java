package models;

/**
 * ============================================================================
 * Teacher class - Another example of INHERITANCE
 * ============================================================================
 * Teacher also inherits from Person, just like Student
 * Teacher and Student are "siblings" - they share the same parent
 * ============================================================================
 */
public class Teacher extends Person {
    // Teacher's own variables
    private String subject;
    private double salary;

    // Constructor
    public Teacher(String name, int age, String subject, double salary) {
        // Call parent constructor
        super(name, age);
        
        // Set teacher-specific variables
        this.subject = subject;
        this.salary = salary;
    }

    // Getters
    public String getSubject() {
        return subject;
    }

    public double getSalary() {
        return salary;
    }

    // Setters
    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // POLYMORPHISM: Same method name as Student, different behavior
    @Override
    public void showInfo() {
        System.out.println("--- TEACHER INFO ---");
        System.out.println("Name: " + getName());     // Inherited from Person
        System.out.println("Age: " + getAge());       // Inherited from Person
        System.out.println("Subject: " + subject);
        System.out.println("Salary: $" + salary);
        System.out.println("--------------------");
    }
}

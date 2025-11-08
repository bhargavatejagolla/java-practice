// Superclass
class Person {
    String name;
    int age;

    // Superclass constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Person constructor called.");
    }

    // Method to be overridden
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

// Subclass
class Student extends Person {
    String studentId;

    // Subclass constructor
    public Student(String name, int age, String studentId) {
        // Call superclass constructor
        super(name, age);
        this.studentId = studentId;
        System.out.println("Student constructor called.");
    }

    // Overriding the method
    @Override
    public void displayInfo() {
        // Call the superclass version (optional)
        super.displayInfo();
        System.out.println("Student ID: " + studentId);
    }
}

// Main class to test
public class simple3 {
    public static void main(String[] args) {
        Student s1 = new Student("Rahul Sharma", 21, "STU1024");
        System.out.println("\n--- Displaying Student Information ---");
        s1.displayInfo();
    }
}

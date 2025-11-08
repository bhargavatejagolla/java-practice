public class Student {
    // Instance variables
    private int rollNo;
    private String name;
    private double marks;

    // Default constructor
    public Student() {
        // Calling parameterized constructor using this()
        this(0, "Unknown", 0.0);
        System.out.println("Default constructor called.\n");
    }

    // Parameterized constructor
    public Student(int rollNo, String name, double marks) {
        // Using 'this' to refer to instance variables
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    // Instance method to display student details
    public void displayDetails() {
        System.out.println("Roll No: " + this.rollNo);
        System.out.println("Name: " + this.name);
        System.out.println("Marks: " + this.marks);
    }

    // Another instance method calling another method using 'this'
    public void show() {
        System.out.println("Calling displayDetails() using this keyword:");
        this.displayDetails(); // using 'this' to call another instance method
    }

    // Main method to test the program
    public static void main(String[] args) {
        Student s1 = new Student(101, "Rohit Mehra", 89.5);
        s1.show();

        Student s2 = new Student();
        s2.show();
    }
}

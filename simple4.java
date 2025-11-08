public class simple4 {
    // Private variables (accessible only inside this class)
    private int empid;
    private String name;
    private double sal; // basic salary

    // Constructor
    public simple4(int empid, String name, double sal) {
        this.empid = empid;
        this.name = name;
        this.sal = sal;
    }

    // Private method to update salary
    private void updateSal() {
        double da = 0.85 * sal; // Dearness Allowance = 85% of basic
        double hra = 0.30 * sal; // House Rent Allowance = 30% of basic
        double total = sal + da + hra;

        System.out.println("Updated Total Salary: " + total);
    }

    // Public method to display simple4 details
    public void showEmployeeDetails() {
        System.out.println("Employee ID: " + empid);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + sal);

        // Accessing the private method from inside the same class
        updateSal();
    }

    // Main method to test
    public static void main(String[] args) {
        simple4 e1 = new simple4(101, "Riya Sharma", 25000);
        e1.showEmployeeDetails();
    }
}

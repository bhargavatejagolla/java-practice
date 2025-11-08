// Interface 1
interface Addition {
    void add(int a, int b);
}

// Interface 2
interface Subtraction {
    void subtract(int a, int b);
}

// Interface 3
interface Multiplication {
    void multiply(int a, int b);
}

// Interface 4
interface Division {
    void divide(int a, int b);
}

// Class implementing multiple interfaces (Multiple Inheritance)
public class simple9 implements Addition, Subtraction, Multiplication, Division {

    public void add(int a, int b) {
        System.out.println("Addition: " + (a + b));
    }

    public void subtract(int a, int b) {
        System.out.println("Subtraction: " + (a - b));
    }

    public void multiply(int a, int b) {
        System.out.println("Multiplication: " + (a * b));
    }

    public void divide(int a, int b) {
        if (b != 0)
            System.out.println("Division: " + (a / b));
        else
            System.out.println("Division by zero not allowed");
    }

    // Main method
    public static void main(String[] args) {
        simple9 obj = new simple9();

        int num1 = 20, num2 = 10;

        obj.add(num1, num2);
        obj.subtract(num1, num2);
        obj.multiply(num1, num2);
        obj.divide(num1, num2);
    }
}

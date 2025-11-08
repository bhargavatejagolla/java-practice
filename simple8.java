// User-defined Exception
class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

public class simple8 {

    public static void main(String[] args) {
        // --- Predefined Exception Example ---
        System.out.println("Predefined Exception Example:");
        try {
            int a = 10, b = 0;
            int result = a / b; // ❌ ArithmeticException
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught Predefined Exception: " + e);
        }

        // --- User-defined Exception Example ---
        System.out.println("\nUser-defined Exception Example:");
        try {
            int age = 15;
            if (age < 18) {
                throw new InvalidAgeException("Not eligible to vote");
            } else {
                System.out.println("Eligible to vote");
            }
        } catch (InvalidAgeException e) {
            System.out.println("Caught User-defined Exception: " + e);
        }
    }
}

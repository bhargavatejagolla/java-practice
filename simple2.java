public class simple2 {
    private String accNumber;
    private double balance;

    // Parameterized constructor with validation
    public simple2(String accNumber, double balance) {
        if (accNumber == null || accNumber.isEmpty()) {
            System.err.println("Error: Account number cannot be null or empty.");
        } else if (balance < 0) {
            System.err.println("Error: Balance cannot be negative.");
        } else {
            this.accNumber = accNumber;
            this.balance = balance;
            System.out.println("Account created successfully!");
            System.out.println("Account Number: " + this.accNumber);
            System.out.println("Balance: " + this.balance);
        }
    }

    // Main method to test the class
    public static void main(String[] args) {
        // Valid account
        simple2 b1 = new simple2("ACC12345", 5000.0);

        // Invalid account number
        simple2 b2 = new simple2("", 1000.0);

        // Invalid balance
        simple2 b3 = new simple2("ACC67890", -250.0);
    }
}

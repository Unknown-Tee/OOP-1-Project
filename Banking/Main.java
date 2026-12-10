package Banking;

public class Main {
    /**
     * @param args
     */
    public static void main(String[] args) {
        // Creating objects using both constructors
        BankAccount acc1 = new BankAccount("ACC001", "Alice Wanjiru", "Savings", 5000);
        BankAccount acc2 = new BankAccount();

        // Modifying attributes using setters (acc2 started with default values)
        acc2.setAccountNumber("ACC002");
        acc2.setAccountHolder("Brian Otieno");
        acc2.setAccountType("Current");

        System.out.println("=== Account details ===");
        acc1.displayAccountDetails();
        acc2.displayAccountDetails();

        // Accessing information using getters
        System.out.println("=== Using getters ===");
        System.out.println(acc1.getAccountHolder() + " has " + acc1.getBalance()
                + " in a " + acc1.getAccountType() + " account.");

        // Valid transactions
        System.out.println("\n=== Valid transactions ===");
        acc1.deposit(1500);
        acc1.withdraw(700);
        acc2.deposit(3000);

        // Invalid transactions
        System.out.println("\n=== Invalid transactions ===");
        acc1.deposit(-200);       // negative deposit
        acc1.withdraw(0);         // zero withdrawal
        acc2.withdraw(10000);     // more than balance
        acc2.setAccountHolder(""); // empty name
        acc2.setAccountType("Fixed"); // invalid type

        // Invalid object creation, handled with try/catch
    try {
    BankAccount bad = new BankAccount("ACC003", "Carol", "Savings", -500);
    bad.displayAccountDetails();   // only runs if creation succeeded
} catch (IllegalArgumentException e) {
    System.out.println("Could not create account: " + e.getMessage());
} 


    }
}
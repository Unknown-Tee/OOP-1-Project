package Banking;

public class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private String accountType;   // "Savings" or "Current"
    private double balance;

    // 1. Default constructor
    public BankAccount() {
        this.accountNumber = "Not set";
        this.accountHolder = "Not set";
        this.accountType = "Savings";
        this.balance = 0.0;
    }

    // 2. Parameterised constructor (invalid data is rejected)
    public BankAccount(String accountNumber, String accountHolder,
                       String accountType, double balance) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder cannot be empty.");
        }
        if (!isValidType(accountType)) {
            throw new IllegalArgumentException("Account type must be Savings or Current.");
        }
        if (balance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.accountNumber = accountNumber.trim();
        this.accountHolder = accountHolder.trim();
        this.accountType = capitalise(accountType);
        this.balance = balance;
    }

    // 3. Getters
    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public String getAccountType()   { return accountType; }
    public double getBalance()       { return balance; }

    // 4. Setters (only where necessary)
    // No setBalance(): the balance should only change through deposit/withdraw.
    public void setAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            System.out.println("Error: Account number cannot be empty.");
            return;
        }
        this.accountNumber = accountNumber.trim();
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            System.out.println("Error: Account holder cannot be empty.");
            return;
        }
        this.accountHolder = accountHolder.trim();
    }

    public void setAccountType(String accountType) {
        if (!isValidType(accountType)) {
            System.out.println("Error: Account type must be Savings or Current.");
            return;
        }
        this.accountType = capitalise(accountType);
    }

    // 5. deposit()
    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Deposit must be a positive amount.");
            return false;
        }
        balance += amount;
        System.out.println("Deposited " + amount + ". New balance: " + balance);
        return true;
    }

    // 6. withdraw()
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Withdrawal must be a positive amount.");
            return false;
        }
        if (amount > balance) {
            System.out.println("Error: Insufficient funds. Available balance: " + balance);
            return false;
        }
        balance -= amount;
        System.out.println("Withdrew " + amount + ". New balance: " + balance);
        return true;
    }

    // 7. displayAccountDetails()
    public void displayAccountDetails() {
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Type   : " + accountType);
        System.out.println("Balance        : " + balance);
        System.out.println("-----------------------------");
    }

    // Helpers
    private boolean isValidType(String type) {
        return type != null && (type.equalsIgnoreCase("Savings")
                             || type.equalsIgnoreCase("Current"));
    }

    private String capitalise(String type) {
        return type.equalsIgnoreCase("Savings") ? "Savings" : "Current";
    }
}
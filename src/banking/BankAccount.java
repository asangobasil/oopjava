package banking;

public class BankAccount {

    // Private attributes (encapsulation)
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    // Default constructor
    public BankAccount() {
        this.accountNumber = "DEFAULT001";
        this.accountHolder = "Unknown";
        this.accountType = "Savings";
        this.balance = 0.0;
    }

    // Parameterised constructor
    public BankAccount(String accountNumber, String accountHolder,
                       String accountType, double balance) {

        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }

        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder cannot be empty.");
        }

        if (!accountType.equalsIgnoreCase("Savings")
                && !accountType.equalsIgnoreCase("Current")) {
            throw new IllegalArgumentException("Invalid account type.");
        }

        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative.");
        }

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.accountType = accountType;
        this.balance = balance;
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    // Setters where appropriate
    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            System.out.println("Account holder cannot be empty.");
        } else {
            this.accountHolder = accountHolder;
        }
    }

    public void setAccountType(String accountType) {
        if (accountType == null ||
            (!accountType.equalsIgnoreCase("Savings")
            && !accountType.equalsIgnoreCase("Current"))) {
            System.out.println("Invalid account type.");
        } else {
            this.accountType = accountType;
        }
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit must be positive.");
        } else {
            balance += amount;
            System.out.println("Deposit successful: KSh " + amount);
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal must be positive.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful: KSh " + amount);
        }
    }

    // Display account details
    public void displayAccountDetails() {
        System.out.println("\n--- BANK ACCOUNT DETAILS ---");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: KSh " + balance);
    }
}

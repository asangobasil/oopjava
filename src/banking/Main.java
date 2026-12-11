package banking;

public class Main {

    public static void main(String[] args) {

        // Create first account using parameterised constructor
        BankAccount account1 = new BankAccount(
            "ACC001", "Basil", "Savings", 10000
        );

        // Create second account using parameterised constructor
        BankAccount account2 = new BankAccount(
            "ACC002", "John", "Current", 20000
        );

        // Demonstrate default constructor
        BankAccount account3 = new BankAccount();

        // Access information using getters
        System.out.println("Account Holder: " + account1.getAccountHolder());
        System.out.println("Account Balance: " + account1.getBalance());

        // Demonstrate setter
        account2.setAccountHolder("John Kamau");
        account2.setAccountType("Savings");

        // Deposit money
        account1.deposit(5000);

        // Withdraw money
        account2.withdraw(3000);

        // Handle invalid transactions
        account1.deposit(-500);
        account2.withdraw(50000);

        // Display account details
        account1.displayAccountDetails();
        account2.displayAccountDetails();
        account3.displayAccountDetails();
    }
}



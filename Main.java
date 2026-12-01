
import java.util.Scanner;

// Custom Exception
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

// Bank Account Class
class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(String number, String holder, double balance) {
        this.accountNumber = number;
        this.accountHolder = holder;
        this.balance = balance;
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid deposit amount!");
        }

        balance += amount;
    }

    // Withdraw
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid withdrawal amount!");
        }

        if (amount > balance) {
            throw new InsufficientFundsException("Not enough balance!");
        }

        balance -= amount;
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        BankAccount account = new BankAccount("1001", "Seije Abucay", 5000);

        System.out.println("=== BANK ACCOUNT SYSTEM ===");
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Account Holder: " + account.getAccountHolder());
        System.out.printf("Balance: $%.2f%n", account.getBalance());

        try {
            System.out.print("Enter withdrawal amount: ");
            double withdraw = input.nextDouble();

            account.withdraw(withdraw);

            System.out.println("Withdrawal successful!");

            System.out.print("Enter deposit amount: ");
            double deposit = input.nextDouble();

            account.deposit(deposit);

            System.out.println("Deposit successful!");

        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Invalid input! Please enter numbers.");

        } finally {
            System.out.printf("Final Balance: $%.2f%n", account.getBalance());
            System.out.println("Transaction completed.");
            input.close();
        }
    }
}

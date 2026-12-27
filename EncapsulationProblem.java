/*
 * Problem: Bank Account using Encapsulation
 *
 * Create a class BankAccount with private fields:
 *   - accountNumber (String)
 *   - accountHolder (String)
 *   - balance (double)
 *
 * Provide public getter methods for all fields, and a setter
 * for accountHolder. The balance should not be set directly;
 * instead provide:
 *   - deposit(amount)  - adds money if amount is positive
 *   - withdraw(amount) - deducts money only if amount is positive
 *                        and does not exceed the balance
 *
 * In main(), create an account, deposit and withdraw money,
 * try an invalid withdrawal, and print the final details.
 */

class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited Rs. " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew Rs. " + amount);
        } else {
            System.out.println("Withdrawal failed: invalid amount or insufficient balance");
        }
    }
}

public class EncapsulationProblem {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("ACC1001", "Nithin", 10000);

        account.deposit(5000);
        account.withdraw(3000);
        account.withdraw(20000);

        System.out.println();
        System.out.println("Account Number : " + account.getAccountNumber());
        System.out.println("Account Holder : " + account.getAccountHolder());
        System.out.println("Balance        : Rs. " + account.getBalance());
    }
}

/*
 * Problem: ATM Machine using Encapsulation
 *
 * Create a class ATM with private fields:
 *   - pin (int)
 *   - balance (double)
 *
 * The pin and balance should never be accessed directly.
 * Provide methods:
 *   - checkBalance(enteredPin)        - shows balance only
 *                                       if the pin is correct
 *   - withdraw(enteredPin, amount)    - withdraws only if the
 *                                       pin is correct and the
 *                                       amount is positive and
 *                                       within the balance
 *   - changePin(oldPin, newPin)       - changes pin only if
 *                                       the old pin is correct
 *                                       and new pin is 4 digits
 *
 * In main(), create an ATM, try a wrong pin, check balance
 * with the correct pin, withdraw money, change the pin,
 * and check balance with the new pin.
 */

class ATM {
    private int pin;
    private double balance;

    ATM(int pin, double balance) {
        this.pin = pin;
        this.balance = balance;
    }

    private boolean isPinCorrect(int enteredPin) {
        return enteredPin == pin;
    }

    public void checkBalance(int enteredPin) {
        if (isPinCorrect(enteredPin)) {
            System.out.println("Balance: Rs. " + balance);
        } else {
            System.out.println("Wrong PIN. Access denied.");
        }
    }

    public void withdraw(int enteredPin, double amount) {
        if (!isPinCorrect(enteredPin)) {
            System.out.println("Wrong PIN. Withdrawal denied.");
        } else if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew Rs. " + amount + ". Balance left: Rs. " + balance);
        } else {
            System.out.println("Invalid amount or insufficient balance.");
        }
    }

    public void changePin(int oldPin, int newPin) {
        if (!isPinCorrect(oldPin)) {
            System.out.println("Wrong old PIN. PIN not changed.");
        } else if (newPin >= 1000 && newPin <= 9999) {
            pin = newPin;
            System.out.println("PIN changed successfully.");
        } else {
            System.out.println("New PIN must be 4 digits.");
        }
    }
}

public class EncapsulationATMProblem {
    public static void main(String[] args) {
        ATM atm = new ATM(1234, 50000);

        atm.checkBalance(0000);      // wrong pin
        atm.checkBalance(1234);      // correct pin
        atm.withdraw(1234, 10000);
        atm.changePin(1234, 5678);
        atm.checkBalance(5678);      // new pin
    }
}

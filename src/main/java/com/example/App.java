package com.example;

class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("₹" + amount + " deposited successfully.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn successfully.");
        }
    }

    public void checkBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }
}

public class App {
    public static void main(String[] args) {

        BankAccount account = new BankAccount(1000);

        if (args.length < 1) {
            System.out.println("Usage:");
            System.out.println("1 <amount> : Deposit");
            System.out.println("2 <amount> : Withdraw");
            System.out.println("3 : Check Balance");
            return;
        }

        int choice = Integer.parseInt(args[0]);

        switch (choice) {

            case 1:
                if (args.length < 2) {
                    System.out.println("Please provide deposit amount.");
                    return;
                }
                account.deposit(Double.parseDouble(args[1]));
                break;

            case 2:
                if (args.length < 2) {
                    System.out.println("Please provide withdrawal amount.");
                    return;
                }
                account.withdraw(Double.parseDouble(args[1]));
                break;

            case 3:
                account.checkBalance();
                break;

            default:
                System.out.println("Invalid choice. Use 1, 2, or 3.");
        }
    }
}

package com.binarybrains;
import java.util.Scanner;

class BankAccount {

    private double balance;

    BankAccount(double startingBalance) {
        this.balance = startingBalance;
    }

    double getBalance() {
        return balance;
    }

    void deposit(double amount) {
        balance += amount;
    }

    boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }
}


class ATM {

    private BankAccount account;
    private Scanner sc;

    ATM(BankAccount account) {
        this.account = account;
        this.sc = new Scanner(System.in);
    }

    void checkBalance() {
        System.out.println("Your current balance is: Rs. " + account.getBalance());
    }

    void deposit() {
        System.out.print("Enter amount to deposit: Rs. ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid amount! Please enter more than 0.");
            return;
        }

        account.deposit(amount);
        System.out.println("Rs. " + amount + " deposited successfully.");
        System.out.println("Updated balance: Rs. " + account.getBalance());
    }

    void withdraw() {
        System.out.print("Enter amount to withdraw: Rs. ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid amount! Please enter more than 0.");
            return;
        }


        boolean success = account.withdraw(amount);

        if (success) {
            System.out.println("Rs. " + amount + " withdrawn successfully.");
            System.out.println("Remaining balance: Rs. " + account.getBalance());
        } else {
            System.out.println("Insufficient balance! You only have Rs. " + account.getBalance());
        }
    }

    void start() {
        System.out.println("=== Welcome to the ATM ===");
        System.out.println();

        int choice = 0;

        while (choice != 4) {
            System.out.println("--- Main Menu ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            // validating input
            while (!sc.hasNextInt()) {
                System.out.print("Please enter a valid option (1-4): ");
                sc.next();
            }

            choice = sc.nextInt();
            System.out.println();

            if (choice == 1) {
                checkBalance();

            } else if (choice == 2) {
                deposit();

            } else if (choice == 3) {
                withdraw();

            } else if (choice == 4) {
                System.out.println("Thank you for using the ATM. Goodbye!");

            } else {
                System.out.println("Wrong choice! Please enter between 1 to 4.");
            }

            System.out.println();
        }

        sc.close();
    }
}

public class ATMInterface {

    public static void main(String[] args) {
        // giving user a starting balance of 10000
        BankAccount myAccount = new BankAccount(10000);
        ATM atm = new ATM(myAccount);
        atm.start();
    }
}
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Account {
    private String name;
    private int pin;
    private double balance;

    public Account(String name, int pin) {
        this.name = name;
        this.pin = pin;
        this.balance = 0.0;
    }

    public String getName() {
        return name;
    }

    public int getPin() {
        return pin;
    }

    public double getBalance() {
        return balance;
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
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn successfully.");
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }
}

class ATM {
    private List<Account> accounts = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\n--- ATM SYSTEM ---");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // clear newline

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> login();
                case 3 -> {
                    System.out.println("Thank you for using the ATM System!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void createAccount() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter 4-digit PIN: ");
        int pin = scanner.nextInt();
        scanner.nextLine(); // clear newline

        Account newAccount = new Account(name, pin);
        accounts.add(newAccount);
        System.out.println("Account created successfully!");
    }

    private void login() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter PIN: ");
        int pin = scanner.nextInt();
        scanner.nextLine(); // clear newline

        Account account = findAccount(name, pin);

        if (account != null) {
            System.out.println("Login successful!");
            operateAccount(account);
        } else {
            System.out.println("Invalid name or PIN. Try again.");
        }
    }

    private Account findAccount(String name, int pin) {
        for (Account acc : accounts) {
            if (acc.getName().equals(name) && acc.getPin() == pin) {
                return acc;
            }
        }
        return null;
    }

    private void operateAccount(Account account) {
        while (true) {
            System.out.println("\n--- Account Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Logout");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // clear newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter deposit amount: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();
                    account.deposit(amount);
                }
                case 2 -> {
                    System.out.print("Enter withdrawal amount: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();
                    account.withdraw(amount);
                }
                case 3 -> System.out.println("Current Balance: ₹" + account.getBalance());
                case 4 -> {
                    System.out.println("Logged out successfully.");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }
}

public class ATMSystem {
    public static void main(String[] args) {
        ATM atm = new ATM();
        atm.start();
    }
}

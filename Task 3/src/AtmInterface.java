import java.util.Scanner;

class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= 5000 && (balance - amount) >= 1000) {
            balance -= amount;
            return true;
        }
        return false;
    }
}

class ATM {
    private BankAccount account;
    private Scanner sc;

    public ATM(BankAccount account) {
        this.account = account;
        this.sc = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            System.out.println("\n--- ATM INTERFACE ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    System.out.print("Enter deposit amount: ");
                    double depositAmt = sc.nextDouble();
                    deposit(depositAmt);
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmt = sc.nextDouble();
                    withdraw(withdrawAmt);
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM!");
                    return;
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }

    public void checkBalance() {
        System.out.println("Current Balance: $" + account.getBalance());
    }

    public void deposit(double amount) {
        if (account.deposit(amount)) {
            System.out.println("Successfully deposited $" + amount);
            System.out.println("Updated Balance: $" + account.getBalance());
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        } else if (amount > 5000) {
            System.out.println("Transaction failed! Maximum withdrawal limit per transaction is $5000.");
        } else if ((account.getBalance() - amount) < 1000) {
            System.out.println("Transaction failed! Minimum balance of $1000 must be maintained.");
        } else if (account.withdraw(amount)) {
            System.out.println("Successfully withdrew $" + amount);
            System.out.println("Updated Balance: $" + account.getBalance());
        } else {
            System.out.println("Transaction failed!");
        }
    }
}

public class AtmInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double initialAmount = 0;

        while (true) {
            System.out.print("Enter initial balance to create bank account (Min $1000): ");
            initialAmount = sc.nextDouble();
            if (initialAmount >= 1000) {
                break;
            }
            System.out.println("Initial balance must be at least $1000. Try again.");
        }

        BankAccount userAccount = new BankAccount(initialAmount);
        ATM atm = new ATM(userAccount);

        atm.start();
    }
}
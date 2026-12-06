package oopstest;

class BankAccount {

    private long accountNumber;
    private double balance;

    BankAccount(long accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    public void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

public class Question10 {
    public static void main(String[] args) {

        BankAccount b = new BankAccount(12345, 5000);

        b.display();

        b.deposit(2000);
        b.withdraw(1000);
        b.withdraw(10000);

        b.display();
    }
}
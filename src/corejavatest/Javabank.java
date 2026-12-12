package corejavatest;
class BankAccount {

    int accountNumber;
    String holderName;
    double balance;

    BankAccount(int accNo, String name, double bal) {
        accountNumber = accNo;
        holderName = name;
        balance = bal;
    }

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited Amount: " + amount);
    }

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Current Balance: " + balance);
    }
}

public class Javabank {

    public static void main(String[] args) {
        BankAccount obj = new BankAccount(101, "Arul", 5000);
        System.out.println("Account Details");
        obj.displayBalance();
        obj.deposit(2000);
        System.out.println("Updated Account Details");
        obj.displayBalance();
    }
}
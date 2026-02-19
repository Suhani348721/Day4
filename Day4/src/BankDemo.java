class Account {
    protected int accountNumber;
    protected String name;
    protected String accountType;
    protected double balance;
    protected int day, month, year;
    private static int accCounter = 1000;
    Account(String name, String accountType, double balance, int day, int month, int year) {
        this.accountNumber = ++accCounter;
        this.name = name;
        this.accountType = accountType;
        this.balance = balance;
        this.day = day;
        this.month = month;
        this.year = year;
    }
    void checkBalance() {
        System.out.println("Account No: " + accountNumber);
        System.out.println("Name: " + name);
        System.out.println("Current Balance: Rs " + balance);
    }
    void deposit(double amount, int day, int month, int year) {
        balance += amount;
        this.day = day;
        this.month = month;
        this.year = year;
        System.out.println("Rs " + amount + " deposited successfully.");
        System.out.println("Last Deposit Date: " + day + "|" + month + "|" + year);
    }
    void withdraw(double amount) {
        System.out.println("Withdrawal method of Account class");
    }
}
class StandardAccount extends Account {
    StandardAccount(String name, double balance, int day, int month, int year) {
        super(name, "Standard", balance, day, month, year);
    }
    @Override
    void withdraw(double amount) {
        if (amount > 500000) {
            System.out.println("Withdrawal limit exceeded for Standard Account.");
        } else if (amount <= balance) {
            if (amount <= 100000) {
                balance -= amount;
                System.out.println("Rs " + amount + " withdrawn without penalty.");
            } else {
                double penalty = amount * 0.0005;
                balance -= (amount + penalty);
                System.out.println("Rs " + amount + " withdrawn with penalty Rs " + penalty);
            }
        } else {
            System.out.println("Insufficient balance.");
        }
    }
}
class PremiumAccount extends Account {
    PremiumAccount(String name, double balance, int day, int month, int year) {
        super(name, "Premium", balance, day, month, year);
    }
    @Override
    void withdraw(double amount) {
        if (amount > 1000000) {
            System.out.println("Daily withdrawal limit exceeded for Premium Account.");
        } else if (amount <= balance) {
            balance -= amount;
            System.out.println("Rs " + amount + " withdrawn successfully (No penalty).");
        } else {
            System.out.println("Insufficient balance.");
        }
    }
}
public class BankDemo {
    public static void main(String[] args) {
        Account acc;
        acc = new StandardAccount("Ravi", 600000, 10, 1, 2025);
        System.out.println("\n--- Standard Account ---");
        acc.checkBalance();
        acc.deposit(50000, 11, 1, 2025);
        acc.withdraw(200000);
        acc.checkBalance();
        acc = new PremiumAccount("Anita", 1500000, 5, 1, 2025);
        System.out.println("\n--- Premium Account ---");
        acc.checkBalance();
        acc.withdraw(800000);
        acc.checkBalance();
    }
}
import java.util.Scanner;

// Base Account class
class Account {
    String name;
    String accNo;
    String accType;
    double balance;

    Account(String name, String accNo, String accType, double balance) {
        this.name = name;
        this.accNo = accNo;
        this.accType = accType;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    void displayBalance() {
        System.out.println("Balance: " + balance);
    }
}

// Savings Account
class SavAcct extends Account {
    SavAcct(String name, String accNo, double balance) {
        super(name, accNo, "Savings", balance);
    }

    void computeInterest() {
        double interest = balance * 0.05; // 5% interest
        balance += interest;
        System.out.println("Interest added: " + interest);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Not enough balance!");
        }
    }
}

// Current Account
class CurAcct extends Account {
    static final double MIN_BAL = 1000;
    static final double PENALTY = 100;

    CurAcct(String name, String accNo, double balance) {
        super(name, accNo, "Current", balance);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
            checkMinBalance();
        } else {
            System.out.println("Not enough balance!");
        }
    }

    void checkMinBalance() {
        if (balance < MIN_BAL) {
            balance -= PENALTY;
            System.out.println("Balance below ₹" + MIN_BAL + ". Penalty of ₹" + PENALTY + " applied.");
        }
    }
}

// Main class
public class Bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter customer name: ");
        String name = sc.nextLine();
        System.out.print("Enter account number: ");
        String accNo = sc.nextLine();
        System.out.print("Enter initial balance: ");
        double bal = sc.nextDouble();
        System.out.print("Enter account type (1-Savings, 2-Current): ");
        int type = sc.nextInt();

        if (type == 1) {
            SavAcct sa = new SavAcct(name, accNo, bal);
            sa.displayBalance();
            sa.deposit(500);
            sa.computeInterest();
            sa.withdraw(300);
            sa.displayBalance();
        } else if (type == 2) {
            CurAcct ca = new CurAcct(name, accNo, bal);
            ca.displayBalance();
            ca.deposit(500);
            ca.withdraw(1200);
            ca.displayBalance();
        } else {
            System.out.println("Invalid type!");
        }
        sc.close();
    }
}
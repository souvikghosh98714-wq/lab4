
class account {
    protected static int nextAccountNumber = 1001;

    protected int accountNumber;
    protected String accountType;
    protected String name;
    protected double balance;

    protected int lastDepositDay;
    protected int lastDepositMonth;
    protected int lastDepositYear;

    public account(String name, String accountType, double initialBalance) {
        this.accountNumber = nextAccountNumber++;
        this.name = name;
        this.accountType = accountType;
        this.balance = initialBalance;
    }

    public void checkBalance() {
        System.out.println("Account No: " + accountNumber);
        System.out.println("Account Holder: " + name);
        System.out.println("Current Balance: Rs " + balance);
    }

    public void deposit(double amount, int day, int month, int year) {
        balance += amount;
        lastDepositDay = day;
        lastDepositMonth = month;
        lastDepositYear = year;

        System.out.println("Rs " + amount + " deposited successfully.");
        System.out.println("Last Deposit Date: " + day + "/" + month + "/" + year);
    }

    public void withdraw(double amount) {
        System.out.println("Withdrawal method of Account class");
    }
}

class StandardAccount extends Account {

    public StandardAccount(String name, double initialBalance) {
        super(name, "Standard", initialBalance);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            if (amount <= 100000) {
                balance -= amount;
                System.out.println("Rs " + amount + " withdrawn (No penalty).");
            } else if (amount <= 500000) {
                double penalty = amount * 0.0005;
                balance -= (amount + penalty);
                System.out.println("Rs " + amount + " withdrawn with penalty Rs " + penalty);
            } else {
                System.out.println("Withdrawal limit exceeded for Standard Account.");
            }
        } else {
            System.out.println("Insufficient balance.");
        }
    }
}

class PremiumAccount extends Account {

    public PremiumAccount(String name, double initialBalance) {
        super(name, "Premium", initialBalance);
    }

    public void withdraw(double amount) {
        if (amount <= 1000000 && amount <= balance) {
            balance -= amount;
            System.out.println("Rs " + amount + " withdrawn successfully (Premium Account).");
        } else {
            System.out.println("Withdrawal limit exceeded or insufficient balance.");
        }
    }
}

public class Bank {
    public static void main(String[] args) {

        Account acc1 = new StandardAccount("Rahul Sharma", 800000);
        Account acc2 = new PremiumAccount("Anita Verma", 1500000);

        System.out.println("\n--- Standard Account Transactions ---");
        acc1.checkBalance();
        acc1.deposit(50000, 5, 1, 2026);
        acc1.withdraw(200000);
        acc1.checkBalance();

        System.out.println("\n--- Premium Account Transactions ---");
        acc2.checkBalance();
        acc2.withdraw(900000);
        acc2.checkBalance();
    }
}
class SavingsAccount {
    public static double annualInterestRate = 6.0;

    public int accountNumber;
    public double balance;

    public SavingsAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public static void setAnnualInterestRate(double rate) {
        annualInterestRate = rate;
    }

    public double calculateInterest() {
        return balance * annualInterestRate / 100;
    }

    public void displayDetails() {
        System.out.println("Account: " + accountNumber
                + ", Balance: $" + balance
                + ", Interest: $" + calculateInterest());
    }
}

public class SavingsAccountDemo {
    public static void main(String[] args) {
        SavingsAccount account1 = new SavingsAccount(1001, 5000);
        SavingsAccount account2 = new SavingsAccount(1002, 8000);

        System.out.println("Interest at 6%:");
        account1.displayDetails();
        account2.displayDetails();

        SavingsAccount.setAnnualInterestRate(7.5);

        System.out.println("\nInterest after the rate changes to 7.5%:");
        account1.displayDetails();
        account2.displayDetails();

        SavingsAccount account3 = new SavingsAccount(1003, 10000);

        System.out.println("\nNew account at the updated rate:");
        account3.displayDetails();
    }
}
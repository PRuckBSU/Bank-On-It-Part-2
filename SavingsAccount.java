import java.io.Serializable;
import java.util.Scanner;

public class SavingsAccount extends CheckingAccount implements Serializable {

    private double interestRate;

    // Default constructor
    public SavingsAccount() {
        super();
        interestRate = 0.05; // default 5% interest
    }

    // Constructor with balance
    public SavingsAccount(double balance) {
        super(balance);
        interestRate = 0.05;
    }

    // Constructor with balance and interest rate
    public SavingsAccount(double balance, double interestRate) {
        super(balance);
        this.interestRate = interestRate;
    }

    // Calculate interest and add to balance
    public void calcInterest() {
        double interest = getBalance() * interestRate;
        setBalance(getBalance() + interest);
    }

    // Getter & Setter
    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    // Test main
    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount(1000);
        System.out.println("Initial balance: " + sa.getBalanceString());
        sa.calcInterest();
        System.out.println("Balance after interest: " + sa.getBalanceString());
    }
}

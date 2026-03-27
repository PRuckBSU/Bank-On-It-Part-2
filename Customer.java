import java.io.Serializable;
import java.util.Scanner;

public class Customer extends User implements Serializable {

    private CheckingAccount checking;
    private SavingsAccount savings;

    public Customer() {
        checking = new CheckingAccount();
        savings = new SavingsAccount();
    }

    public Customer(String userName, String PIN) {
        setUserName(userName);
        setPIN(PIN);
        checking = new CheckingAccount();
        savings = new SavingsAccount();
    }

    public static void main(String[] args) {
        Customer c = new Customer("Alice", "1111");

        if (c.login()) {
            System.out.println("Login Successful");
            c.start();
        } else {
            System.out.println("Login Failed");
        }
    }

    @Override
    public String menu() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\nCustomer Menu");
        System.out.println("0) Exit");
        System.out.println("1) Manage Checking Account");
        System.out.println("2) Manage Savings Account");
        System.out.println("3) change PIN");
        System.out.print("Action (0-3): ");

        return sc.nextLine();
    }

    @Override
    public void start() {
        while (true) {
            int choice;

            try {
                choice = Integer.parseInt(menu());
            } catch (Exception e) {
                System.out.println("Invalid input");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("\nChecking Account");
                    checking.start();
                    break;

                case 2:
                    System.out.println("\nSavings Account");
                    savings.start();
                    break;

                case 3:
                    changePin();
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    public void changePin() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter new PIN: ");
        String newPin = sc.nextLine();

        setPIN(newPin);
        System.out.println("PIN successfully updated.");
    }

    @Override
    public String getReport() {
        return "User: " + getUserName()
                + ", Checking: " + checking.getBalanceString()
                + ", Savings: " + savings.getBalanceString();
    }

    public CheckingAccount getChecking() {
        return checking;
    }

    public SavingsAccount getSavings() {
        return savings;
    }
}

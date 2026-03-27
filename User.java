import java.io.Serializable;
import java.util.Scanner;

public abstract class User implements HasMenu, Serializable {

    private String userName;
    private String PIN;

    public User() {
        this.userName = "";
        this.PIN = "";
    }

    public User(String userName, String PIN) {
        this.userName = userName;
        this.PIN = PIN;
    }

    public boolean login() {
        Scanner sc = new Scanner(System.in);
        System.out.print("User name: ");
        String inputUser = sc.nextLine();
        System.out.print("PIN: ");
        String inputPin = sc.nextLine();
        return login(inputUser, inputPin);
    }

    public boolean login(String userName, String PIN) {
        return this.userName.equals(userName) && this.PIN.equals(PIN);
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserName() {
        return userName;
    }

    public void setPIN(String PIN) {
        this.PIN = PIN;
    }

    public String getPIN() {
        return PIN;
    }

    @Override
    public abstract String getReport();
}

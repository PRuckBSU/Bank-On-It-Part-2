public class Admin extends User {

    public Admin() {
        setUserName("admin");
        setPIN("0000");
    }

    @Override
    public String menu() {
        System.out.println("\nAdmin Menu");
        System.out.println("0) Exit this menu");
        System.out.println("1) Full customer report");
        System.out.println("2) Add user");
        System.out.println("3) Apply interest to savings accounts");
        System.out.print("Action: ");
        return new java.util.Scanner(System.in).nextLine();
    }

    @Override
    public void start() {
        // DO NOTHING (handled in Bank)
    }

    @Override
    public String getReport() {
        return "Admin user: " + getUserName();
    }
}

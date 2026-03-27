 public void saveCustomers() {
        try {
            ObjectOutputStream out = new ObjectOutputStream(
                    new FileOutputStream("customers.dat"));
            out.writeObject(customers);
            out.close();
        } catch (Exception e) {
            System.out.println("Error saving data");
        }
    }

    public void loadCustomers() {
        try {
            ObjectInputStream in = new ObjectInputStream(
                    new FileInputStream("customers.dat"));
            customers = (CustomerList) in.readObject();
            in.close();
        } catch (Exception e) {
            System.out.println("No data found, loading sample data");
            loadSampleCustomers();
        }
    }
}

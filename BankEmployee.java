public class BankEmployee {
    private int id;
    private String name;
    private String role;

    public BankEmployee(int id, String name, String role) {
        this.id = id;
        this.name = name;
        this.role = role;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public boolean approveTransaction(Transaction t) {
        if (t == null) return false;
        // Simple placeholder approval logic: approve all non-negative amount transactions
        return t.getAmount() >= 0;
    }

    public void manageAccount(Account a) {
        if (a == null) return;
        // Placeholder management action: print account summary to stdout
        System.out.println("Employee " + name + " managing account: " + a.getAccountNumber() + ", balance=" + a.getBalance());
    }

    @Override
    public String toString() {
        return "BankEmployee{id=" + id + ", name='" + name + "', role='" + role + "'}";
    }
}

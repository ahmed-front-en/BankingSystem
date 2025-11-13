import java.util.ArrayList;
import java.util.List;

public class Customer {
    private int id;
    private String name;
    private List<Account> accounts;

    public Customer(int id, String name) {
        this.id = id;
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public Customer(int id, String name, List<Account> accounts) {
        this.id = id;
        this.name = name;
        this.accounts = (accounts != null) ? accounts : new ArrayList<>();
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

    public List<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
    }

    public void addAccount(Account a) {
        if (a != null) {
            accounts.add(a);
        }
    }

    public boolean removeAccount(int accountId) {
        return accounts.removeIf(a -> a != null && a.getId() == accountId);
    }

    @Override
    public String toString() {
        return "Customer{id=" + id + ", name='" + name + "', accounts=" + accounts.size() + "}";
    }
}

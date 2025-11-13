import java.util.List;

public class BankSestem {
    private Bank bank;

    public BankSestem(Bank bank) {
        this.bank = bank;
    }

    private Customer findCustomerById(int customerId) {
        if (bank == null) return null;
        List<Customer> customers = bank.getCustomers();
        if (customers == null) return null;
        for (Customer c : customers) {
            if (c != null && c.getId() == customerId) return c;
        }
        return null;
    }

    private Account findAccountById(Customer customer, int accountId) {
        if (customer == null) return null;
        List<Account> accounts = customer.getAccounts();
        if (accounts == null) return null;
        for (Account a : accounts) {
            if (a != null && a.getId() == accountId) return a;
        }
        return null;
    }

    public boolean executeDeposit(int customerId, int accountId, double amount) {
        if (amount <= 0) return false;
        Customer c = findCustomerById(customerId);
        Account a = findAccountById(c, accountId);
        if (a == null) return false;
        a.deposit(amount);
        return true;
    }

    public boolean executeWithdraw(int customerId, int accountId, double amount) {
        if (amount <= 0) return false;
        Customer c = findCustomerById(customerId);
        Account a = findAccountById(c, accountId);
        if (a == null) return false;
        return a.withdraw(amount);
    }

    public boolean executeTransfer(int fromCustomerId, int fromAccountId, int toCustomerId, int toAccountId, double amount) {
        if (amount <= 0) return false;
        Customer fromCust = findCustomerById(fromCustomerId);
        Customer toCust = findCustomerById(toCustomerId);
        Account fromAcc = findAccountById(fromCust, fromAccountId);
        Account toAcc = findAccountById(toCust, toAccountId);
        if (fromAcc == null || toAcc == null) return false;
        return fromAcc.transfer(amount, toAcc);
    }

    public Bank getBank() {
        return bank;
    }

    public void setBank(Bank bank) {
        this.bank = bank;
    }
}

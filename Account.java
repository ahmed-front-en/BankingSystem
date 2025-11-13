import java.time.LocalDateTime;

public class Account {
    private int id;
    private String accountNumber;
    private double balance;
    private java.util.List<Transaction> transactions;
    private int transactionCounter = 0;

    public Account(int id, String accountNumber, double balance) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.balance = 0.0;
        this.transactions = new java.util.ArrayList<>();
    }

    public Account(int id, String accountNumber, double balance, java.util.List<Transaction> transactions) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.transactions = (transactions != null) ? transactions : new java.util.ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public java.util.List<Transaction> getTransactions() {
        return transactions;
    }

    public void deposit(double amount) {
        if (amount <= 0) return;
        balance += amount;
        transactions.add(new Transaction(++transactionCounter, amount, LocalDateTime.now(), "DEPOSIT"));
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) return false;
        balance -= amount;
        transactions.add(new Transaction(++transactionCounter, -amount, LocalDateTime.now(), "WITHDRAW"));
        return true;
    }

    public boolean transfer(double amount, Account toAccount) {
        if (toAccount == null) return false;
        if (this.withdraw(amount)) {
            toAccount.deposit(amount);
            transactions.add(new Transaction(++transactionCounter, -amount, LocalDateTime.now(), "TRANSFER_OUT"));
            toAccount.getTransactions().add(new Transaction(++toAccount.transactionCounter, amount, LocalDateTime.now(), "TRANSFER_IN"));
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Account{id=" + id + ", accountNumber='" + accountNumber + "', balance=" + balance + "}";
    }
}

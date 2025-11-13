import java.time.LocalDateTime;

public class Transaction {
    private int id;
    private double amount;
    private LocalDateTime date;
    private String type;

    public Transaction(int id, double amount, LocalDateTime date, String type) {
        this.id = id;
        this.amount = amount;
        this.date = date;
        this.type = type;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDetails() {
        return "Transaction{id=" + id + ", amount=" + amount + ", date=" + date + ", type='" + type + "'}";
    }

    @Override
    public String toString() {
        return getDetails();
    }
}

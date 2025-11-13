public class Main {
    public static void main(String[] args) {

        // 1) Create bank
        Bank bank = new Bank("MyBank");

        // 2) Create customers
        Customer customer1 = new Customer(1, "Ahmed");
        Customer customer2 = new Customer(2, "Omar");

       Account acc1 = new Account(101, "ACC123", 500.0);
Account acc2 = new Account(102, "ACC456", 1200.0);
Account acc3 = new Account(103, "ACC789", 300.0);

// ÑÈØ ÇáÍÓÇÈÇÊ ÈÇáÚãáÇÁ
customer1.addAccount(acc1);
customer1.addAccount(acc2);
customer2.addAccount(acc3);

bank.addCustomer(customer1);
bank.addCustomer(customer2);

BankSestem sestem = new BankSestem(bank);
System.out.println(sestem.getBank());

acc1.deposit(200); // ÅíÏÇÚ
acc1.withdraw(100); // ÓÍÈ
acc1.transfer(50, acc2); // ÊÍæíá Èíä ÍÓÇÈÇÊ äİÓ ÇáÚãíá Ãæ ãÎÊáİ


System.out.println(acc1);
System.out.println(acc2);
System.out.println(acc3);

System.out.println(acc1.getTransactions());


    }
}

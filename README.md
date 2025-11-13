# Banking System | نظام البنك

A simple banking system simulation that demonstrates object-oriented principles in Java. The system allows users to create banks, customers, accounts, and perform basic banking operations like deposit, withdraw, and transfer.

---

## 📋 Table of Contents

- [Description](#description)
- [Installation](#installation)
- [Usage](#usage)
- [Features](#features)
- [Architecture](#architecture)
- [Workflow](#workflow)

---

## 🎯 Description | الوصف

### English

This project is a simplified banking system simulator that demonstrates core banking concepts and OOP principles. It enables:

- Creating a Bank with multiple customers
- Managing customer accounts
- Recording financial transactions
- Performing banking operations (Deposit, Withdraw, Transfer)

### العربية

هذا المشروع عبارة عن محاكاة لنظام بنك مبسط يوضح المفاهيم الأساسية للبنوك ومبادئ البرمجة كائنية التوجه. يسمح بـ:

- إنشاء بنك يحتوي على عملاء متعددين
- إدارة حسابات العملاء
- تسجيل المعاملات المالية
- تنفيذ العمليات البنكية (إيداع، سحب، تحويل)

---

## 🔧 Installation | التثبيت

### Requirements

- Java Development Kit (JDK) 8 or higher

### Steps | الخطوات

1. **Clone or download the project:**

   ```bash
   cd BankingSystem
   ```

2. **Compile all Java files:**

   ```powershell
   javac *.java
   ```

3. **Run the main program:**
   ```powershell
   java Main
   ```

---

## 💻 Usage | الاستخدام

### Basic Example | مثال أساسي

```java
// Create a Bank
Bank bank = new Bank("National Bank");

// Create Customers
Customer customer1 = new Customer(1, "Ahmed");
Customer customer2 = new Customer(2, "Fatima");

// Create Accounts
Account account1 = new Account(101, "ACC-001");
Account account2 = new Account(102, "ACC-002");

// Add accounts to customers
customer1.addAccount(account1);
customer2.addAccount(account2);

// Add customers to bank
bank.addCustomer(customer1);
bank.addCustomer(customer2);

// Create Banking System
BankSestem system = new BankSestem(bank);

// Execute Operations
system.executeDeposit(1, 101, 500.0);      // Deposit 500 into customer1's account
system.executeWithdraw(1, 101, 100.0);     // Withdraw 100 from customer1's account
system.executeTransfer(1, 101, 2, 102, 200.0);  // Transfer 200 from customer1 to customer2

// View transactions
List<Transaction> transactions = account1.getTransactions();
for (Transaction t : transactions) {
    System.out.println(t.getDetails());
}
```

---

## ✨ Features | المميزات

### Core Features

- ✅ **Multi-level hierarchy**: Bank → Customers → Accounts → Transactions
- ✅ **Financial Operations**: Deposit, Withdraw, Transfer
- ✅ **Transaction History**: Every operation is recorded with timestamp and type
- ✅ **Customer Management**: Add/remove customers and their accounts
- ✅ **Employee Management**: Bank employees can approve transactions and manage accounts
- ✅ **Balance Tracking**: Real-time balance updates

### Advanced Features

- 🔹 Transaction logging with date and type
- 🔹 Account number tracking
- 🔹 Employee approval system
- 🔹 Transfer between accounts/customers
- 🔹 Extensible design for future enhancements

---

## 🏗️ Architecture | الهيكل

### Class Diagram

| Class            | Responsibility                        | الوصف                           |
| ---------------- | ------------------------------------- | ------------------------------- |
| **Bank**         | Container for customers and employees | يحتوي على العملاء والموظفين     |
| **Customer**     | Manages customer accounts             | يحتوي على الحسابات البنكية      |
| **Account**      | Stores balance and transactions       | يحتوي على الرصيد وسجل المعاملات |
| **Transaction**  | Records financial operations          | يمثل كل عملية مالية             |
| **BankEmployee** | Approves and manages accounts         | يدير ويوافق على العمليات        |
| **BankSestem**   | Orchestrates all operations           | ينظم ويربط جميع العمليات        |

### Relationships | العلاقات

```
Bank
├── List<Customer>
│   └── Customer
│       └── List<Account>
│           └── Account
│               ├── balance (double)
│               └── List<Transaction>
│                   └── Transaction (id, amount, date, type)
├── List<BankEmployee>
│   └── BankEmployee (id, name, role)
```

---

## 🔄 Workflow | سير العمل

### 1️⃣ Initialization Phase | مرحلة التهيئة

```
Create Bank → Create Customers → Create Accounts
     ↓             ↓                    ↓
   Name         Name, ID          AccountNumber, ID
```

### 2️⃣ Setup Phase | مرحلة الإعداد

```
Add Accounts to Customers → Add Customers to Bank → Create BankSestem
            ↓                         ↓                      ↓
       Link Relationship        Build Hierarchy       Ready for Operations
```

### 3️⃣ Operations Phase | مرحلة العمليات

#### **Deposit Operation** | عملية الإيداع

```
executeDeposit(customerId, accountId, amount)
        ↓
  Find Customer by ID
        ↓
  Find Account in Customer
        ↓
  Call account.deposit(amount)
        ↓
  ✅ Add Transaction with type="DEPOSIT"
```

#### **Withdraw Operation** | عملية السحب

```
executeWithdraw(customerId, accountId, amount)
        ↓
  Validate (amount > 0 && amount ≤ balance)
        ↓
  Call account.withdraw(amount)
        ↓
  ✅ Add Transaction with type="WITHDRAW"
  ❌ Fail if insufficient balance
```

#### **Transfer Operation** | عملية التحويل

```
executeTransfer(fromCustomerId, fromAccountId, toCustomerId, toAccountId, amount)
        ↓
  Find Both Customers & Accounts
        ↓
  Call fromAccount.transfer(amount, toAccount)
        ↓
  ✅ Update Both Balances
  ✅ Record Two Transactions:
     - TRANSFER_OUT (from account)
     - TRANSFER_IN (to account)
```

### 4️⃣ Reporting Phase | مرحلة التقارير

```
Display Account Balances → Display Transaction History
           ↓                          ↓
    Real-time Values        All Operations Recorded
```

---

## 📝 File Structure | هيكل الملفات

```
BankingSystem/
├── Bank.java              # Bank container class
├── Customer.java          # Customer management class
├── Account.java           # Account with balance & transactions
├── Transaction.java       # Transaction record
├── BankEmployee.java      # Employee class with approval methods
├── BankSestem.java        # Main system orchestrator
├── Main.java              # Entry point
└── README.md              # This file
```

---

## 🚀 Sample Output | مثال الإخراج

```
Bank: National Bank
├── Customer: Ahmed (ID: 1)
│   └── Account: ACC-001 | Balance: 200.00
│       ├── Transaction: DEPOSIT | +500.00 | 2025-11-14 10:30:45
│       ├── Transaction: WITHDRAW | -100.00 | 2025-11-14 10:31:12
│       └── Transaction: TRANSFER_OUT | -200.00 | 2025-11-14 10:32:00
│
├── Customer: Fatima (ID: 2)
│   └── Account: ACC-002 | Balance: 200.00
│       └── Transaction: TRANSFER_IN | +200.00 | 2025-11-14 10:32:00
```

---

## 🎓 Learning Outcomes | الفوائد التعليمية

By studying this project, you will learn:

- ✅ Object-Oriented Programming (OOP) principles
- ✅ Encapsulation, Inheritance, Polymorphism
- ✅ Collection frameworks (List, ArrayList)
- ✅ DateTime handling in Java
- ✅ System design and architecture
- ✅ Real-world application modeling

---

## 🔮 Future Enhancements | التحسينات المستقبلية

- [ ] Database integration (SQL/NoSQL)
- [ ] User authentication & authorization
- [ ] Different account types (Savings, Checking, Investment)
- [ ] Interest calculation
- [ ] Loan management
- [ ] ATM simulation
- [ ] Reporting & Analytics
- [ ] Transaction search & filtering
- [ ] Scheduled transactions
- [ ] Multi-currency support

---

## 📧 Contact & Support | التواصل والدعم

For questions or suggestions, feel free to reach out.

---

## 📄 License

This project is open-source and available for educational purposes.

---

**Last Updated**: November 14, 2025 | آخر تحديث: 14 نوفمبر 2025

**Status**: ✅ Fully Functional | حالة المشروع: ✅ يعمل بشكل كامل

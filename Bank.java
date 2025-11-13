public class Bank {
    private String name;
    private java.util.List<Customer> customers;
    private java.util.List<BankEmployee> employees;

    public Bank(String name) {
        this.name = name;
        this.customers = new java.util.ArrayList<>();
        this.employees = new java.util.ArrayList<>();
    }

    public Bank(String name, java.util.List<Customer> customers, java.util.List<BankEmployee> employees) {
        this.name = name;
        this.customers = (customers != null) ? customers : new java.util.ArrayList<>();
        this.employees = (employees != null) ? employees : new java.util.ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public java.util.List<Customer> getCustomers() {
        return customers;
    }

    public void setCustomers(java.util.List<Customer> customers) {
        this.customers = customers;
    }

    public java.util.List<BankEmployee> getEmployees() {
        return employees;
    }

    public void setEmployees(java.util.List<BankEmployee> employees) {
        this.employees = employees;
    }

    public void addCustomer(Customer customer) {
        if (customer != null) {
            customers.add(customer);
        }
    }

    public void addEmployee(BankEmployee employee) {
        if (employee != null) {
            employees.add(employee);
        }
    }

    @Override
    public String toString() {
        return "Bank{name='" + name + "', customers=" + customers.size() + ", employees=" + employees.size() + "}";
    }
}

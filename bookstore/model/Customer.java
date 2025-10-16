package bookstore.model;

public class Customer {
    private String name;
    private String email;
    private double balance;

    public Customer(String name, String email, double balance) {
        this.name = name;
        this.email = email;
        this.balance = balance;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public double getBalance() { return balance; }

    public void decreaseBalance(double amount) {
        if (amount > balance) {
            throw new IllegalArgumentException("Saldo insuficiente para " + name);
        }
        this.balance -= amount;
    }
}

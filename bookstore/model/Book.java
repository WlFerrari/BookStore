package bookstore.model;

public class Book {
    private String title;
    private Author author;
    private double price;
    private int stock;

    public Book(String title, Author author, double price, int stock) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.stock = stock;
    }

    public String getTitle() { return title; }
    public Author getAuthor() { return author; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public void decreaseStock(int quantity) {
        if (quantity > stock) {
            throw new IllegalArgumentException("Estoque insuficiente para o livro: " + title);
        }
        this.stock -= quantity;
    }

    @Override
    public String toString() {
        return title + " - " + author.getName() + " (R$" + price + ")";
    }
}

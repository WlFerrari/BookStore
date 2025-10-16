package bookstore.service;

import bookstore.model.Book;
import bookstore.model.Customer;

public class PurchaseService {
    public void buyBook(Customer customer, Book book, int quantity) {
        double totalPrice = book.getPrice() * quantity;

        if (book.getStock() < quantity) {
            throw new IllegalArgumentException("Estoque insuficiente para o livro: " + book.getTitle());
        }

        if (customer.getBalance() < totalPrice) {
            throw new IllegalArgumentException("Saldo insuficiente para " + customer.getName());
        }

        book.decreaseStock(quantity);
        customer.decreaseBalance(totalPrice);

        System.out.println(customer.getName() + " comprou " + quantity + "x " + book.getTitle() + " por R$" + totalPrice);
    }
}

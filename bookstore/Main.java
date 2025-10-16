package bookstore;

import bookstore.model.*;
import bookstore.repository.BookRepository;
import bookstore.service.BookService;
import bookstore.service.PurchaseService;

public class Main {
    public static void main(String[] args) {
        Author author1 = new Author("Machado de Assis", "Brasileiro");
        Author author2 = new Author("George Orwell", "Britânico");

        Book book1 = new Book("Dom Casmurro", author1, 39.90, 10);
        Book book2 = new Book("1984", author2, 49.90, 5);

        Customer customer = new Customer("João", "joao@email.com", 200);

        BookRepository repository = new BookRepository();
        BookService bookService = new BookService(repository);
        PurchaseService purchaseService = new PurchaseService();

        bookService.addBook(book1);
        bookService.addBook(book2);

        System.out.println("Livros disponíveis:");
        for (Book b : bookService.listBooks()) {
            System.out.println(b);
        }

        purchaseService.buyBook(customer, book2, 2);

        System.out.println("Saldo restante: R$" + customer.getBalance());
        System.out.println("Estoque de '1984': " + book2.getStock());
    }
}

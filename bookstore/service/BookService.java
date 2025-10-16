package bookstore.service;

import bookstore.model.Book;
import bookstore.repository.BookRepository;
import java.util.List;

public class BookService {
    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public void addBook(Book book) {
        repository.addBook(book);
    }

    public List<Book> listBooks() {
        return repository.getAll();
    }

    public Book findBook(String title) {
        return repository.findByTitle(title);
    }
}

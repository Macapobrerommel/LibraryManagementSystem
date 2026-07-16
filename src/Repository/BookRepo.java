package Repository;

import Entity.Book;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

public interface BookRepo {
    public void addBook(Book book);
    List<Book> getAllBooks();
    Book findById(int id);
    public void delete(int id);
    public Book updateBook(Book newBook, int id);




}

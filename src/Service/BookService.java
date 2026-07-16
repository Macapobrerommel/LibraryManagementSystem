package Service;

import Entity.Book;

import java.util.List;

public interface BookService {
    public void addBook(Book book);
    public  void delete(int id);
    Book findBookById(int id);
    List<Book> getAllBook();
    public Book updateBook(Book book, int id);
}

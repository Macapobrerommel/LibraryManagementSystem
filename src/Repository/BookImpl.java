package Repository;

import Entity.Book;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BookImpl implements BookRepo{

    private List<Book> bookList = new ArrayList<>();

    @Override
    public void addBook(Book book) {
        bookList.add(book);
    }

    @Override
    public List<Book> getAllBooks() {
        List<Book> availableBooks = new ArrayList<>();

        for (Book book: bookList){
            if (book.isAvailable()){
                availableBooks.add(book);
            }
        }
        return availableBooks;
    }

    @Override
    public Book findById(int id) {
        return bookList.stream().filter(p -> p.getId() == id).findFirst().orElseThrow(()-> new IllegalArgumentException("Book not found"));
    }

    @Override
    public void delete(int id) {
        bookList.removeIf(p -> p.getId() == id);
    }

    @Override
    public Book updateBook(Book newBook, int id) {
        Book existing = findById(id);

        if (existing == null ){
            return null;
        }
        existing.setNameOfBook(newBook.getNameOfBook());
        existing.setYearOfBook(newBook.getYearOfBook());
        existing.setAuthor(newBook.getAuthor());

        return existing ;
    }


}

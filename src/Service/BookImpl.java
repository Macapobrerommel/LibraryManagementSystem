package Service;

import Entity.Book;
import Repository.BookRepo;

import java.util.List;

public class BookImpl implements BookService    {


    private BookRepo bookRepo;
    private static int nextId;

    public BookImpl(BookRepo bookRepo){
        this.bookRepo = bookRepo;
    }


    @Override
    public void addBook(Book book) {
        bookRepo.addBook(book);
    }

    @Override
    public void delete(int id) {
        bookRepo.delete(id);
    }



    @Override
    public Book findBookById(int id) {
        return bookRepo.findById(id);
    }

    @Override
    public List<Book> getAllBook() {
        return bookRepo.getAllBooks();
    }

    public Book updateBook(Book newBook, int id){

        if (newBook.getNameOfBook() == null || newBook.getNameOfBook().isEmpty()){
            throw new IllegalArgumentException("Name cannot be empty");
        }

        if (newBook.getYearOfBook() == null || newBook.getYearOfBook().isEmpty()){
            throw new IllegalArgumentException("Invalid Age");
        }
        if (newBook.getAuthor() == null || newBook.getAuthor().isEmpty()){
            throw new IllegalArgumentException("Invalid Age");
        }

        return bookRepo.updateBook(newBook,id);
    }


}

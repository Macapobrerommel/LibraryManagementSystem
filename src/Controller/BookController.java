package Controller;

import Entity.Book;
import Service.BookService;
import Service.ServiceInt;

import java.util.List;

public class BookController {

    private BookService bookService;
    private static int nextId;

    public BookController (BookService bookService){
        this.bookService = bookService;
    }

    public void createBook(String name, String year, String author){
        Book book = new Book(name,year,author);
        bookService.addBook(book);

    }

    public List<Book> displayALlBooks(){
        return bookService.getAllBook();
    }
    public void updateBooks(Book newBook, int id){
       Book updateBook = bookService.updateBook(newBook,id);

        if (updateBook != null){
            System.out.println("Student updated succesfully");
        } else{
            System.out.println("Student not found");
        }

    }
    public void delete(int id){
        bookService.delete(id);
    }




}

package Entity;

public class Book {
    private static int nextId = 1;

    private   String nameOfBook;
    private String yearOfBook;
    private String author;
    private int id;
    private boolean available;

    public Book(String nameOfBook, String yearOfBook, String author) {
        this.nameOfBook = nameOfBook;
        this.yearOfBook = yearOfBook;
        this.author = author;
        this.id  = nextId++;
        this.available = true;
    }

    public String getNameOfBook() {
        return nameOfBook;
    }

    public void setNameOfBook(String nameOfBook) {
        this.nameOfBook = nameOfBook;
    }

    public String getYearOfBook() {
        return yearOfBook;
    }

    public void setYearOfBook(String yearOfBook) {
        this.yearOfBook = yearOfBook;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getId() {
        return id;
    }
    public boolean isAvailable(){
        return available;
    }

    public void setAvailable(boolean available){
        this.available = available;
    }


    @Override
    public String toString() {
        return """ 
                Book
                    Name of Book: %s
                    Publishing year of Book: %s
                    Author of the book : %s
                    ID of the book : %d;
                    Available: %b
                """.formatted(nameOfBook,yearOfBook,author,id, available);
    }
}

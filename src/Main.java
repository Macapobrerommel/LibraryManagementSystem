import Controller.Controller;
import Controller.BookController;
import Entity.Book;
import Entity.BorrowRecord;
import Entity.Student;
import Repository.BookImpl;
import Repository.BookRepo;
import Repository.RepositoryImpl;
import Repository.RepositoryInt;
import Service.BookService;
import Service.ServiceIMpl;
import Service.ServiceInt;

import java.util.Scanner;

public class Main {


    static Scanner scanner = new Scanner(System.in);


    static BookController bookController;
    static BookService bookService;

    private static void registerMember(Scanner scanner, Controller controller){

        scanner.nextLine();
        System.out.println("Welcome to Register new Members");
        String name;

        do {
            System.out.print("Enter the Student's name: ");
            name = scanner.nextLine().trim();
        } while (name.isEmpty());


        int age;
        while (true){
            System.out.print("Enter student's age: ");
            if (!scanner.hasNextInt()){
                System.out.println("Please enter a valid number.");
                scanner.nextLine();
                continue;
            }

            age = scanner.nextInt();
            scanner.nextLine();
            if (age > 0){
                break;
            }
            System.out.println("Age must be greater than 0.");
        }

        controller.addStudent(name,age);


    }



    private static void manageMember(ServiceInt serviceInt, Controller controller){
        while (true){

            System.out.println("Manage member information");
            System.out.println(serviceInt.getAllStudent());


            System.out.println("1. Update the student information");
            System.out.println("2. Delete the student information");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");

            if (!scanner.hasNextInt()){
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice){

                case 1:
                    System.out.print("Enter student ID to update: ");
                    if (!scanner.hasNextInt()){
                        System.out.println("Invalid ID.");
                        scanner.nextLine();
                        break;
                    }

                    int stuedentID = scanner.nextInt();
                    scanner.nextLine();

                    Student student = serviceInt.findStudentById(stuedentID);

                    if (student == null){
                        System.out.println("Student not found.");
                        break;
                    }

                    String newName;
                    while (true){
                        System.out.print("Enter new Name: ");
                        newName = scanner.nextLine().trim();

                        if (newName.isEmpty()){
                            System.out.println("Name cannot be empty. Please try again.");
                            continue;
                        }
                        break;
                    }

                    int newAge =0;
                    while (true){
                        System.out.print("Enter new Age: ");

                        if (!scanner.hasNextInt()){
                            System.out.println("Age must be a number.");
                            scanner.nextLine();
                            continue;
                        }

                        newAge = scanner.nextInt();
                        scanner.nextLine();

                        if (newAge <= 0){
                            System.out.println("Age mustt be greater than 0.");
                            continue;
                        }
                        break;
                    }



                    controller.updateStudent(new Student(newName, newAge), stuedentID);
                    System.out.println("Student update Successfully!");
                    break;

                case 2:

                    int delete_id =0;
                    while (true){

                        System.out.print("Enter Student ID to delete: ");
                        if (!scanner.hasNextInt()){
                            System.out.println("Invalid ID");
                            scanner.nextLine();
                            continue;
                        }

                        delete_id = scanner.nextInt();
                        scanner.nextLine();

                        Student student1 = serviceInt.findStudentById(delete_id);

                        if (student1 == null){
                            System.out.print("Student not found: ");
                            continue;
                        }

                        controller.deleteStudent(delete_id);
                        System.out.println("Student information deleted successfully!");
                        break;
                    }


                case 3:
                    System.out.println("Exiting Manager Member Information....");
                    return;
                default:
                    System.out.println("Invalid choice: Please select 1, 2, or 3.");
            }
        }

    }



    private static void userManagement( Scanner scanner, Controller controller, ServiceInt serviceInt){





        System.out.println("Welcome to User management");
        System.out.println("1. Register new Members :");
        System.out.println("2. Manage member information");
        System.out.println("3. Exit");
        System.out.print("Enter your purpose: ");
        int purpose = scanner.nextInt();

        switch (purpose){
            case 1:
                registerMember(scanner, controller);
                break;
            case 2:
                manageMember(serviceInt, controller);
                break;
            case 3:
                break;
            default:
                System.out.println("Invalid choice: Please select 1, 2, or 3.");
        }
    }



    private static  void addBook(BookController bookController, BookService bookService){

        scanner.nextLine();

        System.out.println("Add new Books!");
        String bookTitle;
        do {
            System.out.print("Enter Book title: ");
            bookTitle = scanner.nextLine();

            if (bookTitle.isBlank()){
                System.out.println("Book title shouldn't be empty.");
            }
        } while (bookTitle.isBlank());



        String yearOfBook;
        do {
            System.out.print("Enter Book year: ");
            yearOfBook = scanner.nextLine();

            if (yearOfBook.isBlank()){
                System.out.println("Year of Book shouldn't be Empty");

            } else if (!yearOfBook.matches("\\d+")){
                System.out.println("Year must contain only numbers.");
                yearOfBook = "";
            }
        } while (bookTitle.isBlank());

        String author;
        do {
            System.out.print("Enter Book Author: ");
            author = scanner.nextLine();

            if (author.isBlank()){
                System.out.println("Author shouldn't be Empty");

            }
        } while (author.isBlank());


        bookController.createBook(bookTitle,yearOfBook,author);

        System.out.println(bookService.getAllBook());
        System.out.println("New Book added!");



    }

    private static void updateBook(BookController bookController, BookService bookService){

        System.out.println("=== Update new Book ===");
        bookController.displayALlBooks().forEach(System.out:: println);

        System.out.print("Enter Book ID: ");
        int id = scanner.nextInt();

        Book book = bookService.findBookById(id);

        if (book == null){
            System.out.println("Book not found.");
            return;
        }
        scanner.nextLine();

        String newTitle;
        do {
            System.out.print("New title: ");
            newTitle = scanner.nextLine().trim();

            if (newTitle.isBlank()){
                System.out.println("Name of book shouldn't be empty");
            }
        } while (newTitle.isBlank());

        String newYear;
        do {
            System.out.print("Enter new publication year: ");
            newYear = scanner.nextLine().trim();

            if (newYear.isBlank()){
                System.out.println("Author cannot be empty.");
            }
        } while (newYear.isBlank());


        String newAuthor;
        do {
            System.out.print("Name of new Author: ");
            newAuthor = scanner.nextLine();

            if (newAuthor.isBlank()){
                System.out.println("Author cannot be empty.");
            }
        } while(newAuthor.isBlank());


        Book book1 = new Book(newTitle,newYear,newAuthor);

        bookController.updateBooks(book1,id);

        System.out.println("Book updated successfully");
    }

    private static void deleteBook(BookService bookService, BookController bookController){
        int delBook = 0;
        while (true){
            System.out.println(bookService.getAllBook());

            System.out.print("Enter the ID of the book: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid ID. Please enter a number.");
                scanner.nextLine();
                continue;
            }


            delBook = scanner.nextInt();
            scanner.nextLine();

            Book book = bookService.findBookById(delBook);

            if (book == null){
                System.out.println("Book not found. Try again.");
                continue;
        }

            bookController.delete(delBook);
            System.out.println("Book deleted successfully");
            break;
        }

    }

    private static void borrowBookManagement(BookController bookController, ServiceInt serviceInt, BookService bookService){

        System.out.println("Available Books to Borrow!");
        System.out.println(bookController.displayALlBooks());


        int search = 0;
        System.out.print("Enter Book ID: ");
        search = scanner.nextInt();

        Book book = bookService.findBookById(search);

        if (book == null){
            System.out.print("Book not found.");
            return;
        }
        if (!book.isAvailable()){
            System.out.println("This book is already borrowed");

            return;
        }

        System.out.print("Enter Student ID: ");
        int idStudent = scanner.nextInt();

        Student student = serviceInt.findStudentById(idStudent);

        if (student == null){
            System.out.println("Student not found.");
            return;
        }

        BorrowRecord record = new BorrowRecord(book,student);

        book.setAvailable(false);

        System.out.println("Book borrowed Successfully!");
        System.out.println("Book: " + book.getNameOfBook());
        System.out.println("Student: " + student.getName());
        System.out.println("Borrow Date: " + record.getBorrowDate());
        System.out.println("Due Date: " + record.getDueDate());








    }



    private static void bookMenu(BookController bookController, BookService bookService){




        System.out.println("Book Management");
        System.out.println("1. Add new books");
        System.out.println("2. update book details");
        System.out.println("3. Delete old records");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
        int book = scanner.nextInt();

        switch(book){
            case 1:
                addBook(bookController,bookService);
                break;

            case 2:
              updateBook(bookController,bookService );
                break;

            case 3:
                deleteBook(bookService, bookController);
                break;
            default:
                System.out.println("Invalid choice: Please select 1, 2, or 3.");
            }

        }
    }





    private static void app ( Scanner scanner, Controller controller, BookController bookController, BookService bookService, ServiceInt serviceInt){

    while (true){




        System.out.println("Welcome to Library Management System");
        System.out.println("What do you need for?");
        System.out.println("1. User Management");
        System.out.println("2. Book Management");
        System.out.println("3. Borrow Book Management");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");

        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number between 1 and 4.");
            scanner.nextLine();
            continue;
        }

        int management = scanner.nextInt();
        scanner.nextLine();

        switch (management){

            case 1 -> Main.userManagement(scanner, controller,serviceInt);
            case 2 -> Main.bookMenu(bookController,bookService);
            case 3 -> Main.borrowBookManagement(bookController,serviceInt, bookService);
            case 4 -> {
                System.out.println("Goodbye!");
                System.exit(0);
            }
            default -> System.out.println("Invalid choice. Please select 1, 2, 3, or 4");

        }
    }
}

    public static void main(String[] args) {





        RepositoryInt repositoryInt = new RepositoryImpl();

        ServiceInt serviceInt = new ServiceIMpl(repositoryInt);

        Controller controller = new Controller(serviceInt);

        Scanner scanner = new Scanner(System.in);

        BookRepo bookRepo = new BookImpl();

        BookService bookService = new Service.BookImpl(bookRepo);

        BookController bookController = new BookController(bookService);


        app(scanner, controller , bookController, bookService, serviceInt);























}
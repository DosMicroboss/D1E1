import java.util.Scanner;
import D1E1.*;

public class Main {

    static Library library = new Library();
    static Scanner inp = new Scanner(System.in);

    static void addBook() {
        System.out.print("Title: ");
        String title = inp.nextLine();

        System.out.print("Book ID: ");
        int id = inp.nextInt();
        inp.nextLine();

        System.out.print("Author: ");
        String author = inp.nextLine();

        System.out.print("ISBN: ");
        String isbn = inp.nextLine();

        System.out.print("QTY: ");
        int qty = inp.nextInt();
        inp.nextLine();

        Book book = new Book(id, title, author, isbn, qty);
        library.addItem(book);

        System.out.println("Book has been added!");
    }

    static void addReader() {
        System.out.print("Reader name: ");
        String name = inp.nextLine();

        System.out.print("Reader ID: ");
        int id = inp.nextInt();
        inp.nextLine();

        Reader reader = new Reader(name, id);
        library.registerReader(reader);

        System.out.println("Reader has been added!");
    }

    static void showBooks() {
        library.showAllItems();
    }

    static void showReaders() {
        library.showAllReaders();
    }

    static void borrowBook() {
        System.out.print("Reader ID: ");
        int readerId = inp.nextInt();

        System.out.print("Book ID: ");
        int bookId = inp.nextInt();
        inp.nextLine();

        Reader reader = library.findReaderById(readerId);
        if (reader == null) {
            System.out.println("Reader not found!");
            return;
        }

        Book book = library.findBookById(bookId);
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        book.borrowItem(reader);
    }

    static void returnBook() {
        System.out.print("Reader ID: ");
        int readerId = inp.nextInt();

        System.out.print("Book ID: ");
        int bookId = inp.nextInt();
        inp.nextLine();

        Reader reader = library.findReaderById(readerId);
        if (reader == null) {
            System.out.println("Reader not found!");
            return;
        }

        Book book = library.findBookById(bookId);
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        book.returnItem(reader);
    }

    static void deleteReader() {
        System.out.print("Reader ID to delete: ");
        int readerId = inp.nextInt();
        inp.nextLine();

        Reader reader = library.findReaderById(readerId);

        if (reader == null) {
            System.out.println("Reader not found!");
            return;
        }

        library.deleteReader(reader);
        System.out.println("Reader has been deleted!");
    }

    static void deleteBook() {
        System.out.print("Book ID to delete: ");
        int bookId = inp.nextInt();
        inp.nextLine();

        Book book = library.findBookById(bookId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        library.deleteBook(book);
        System.out.println("Book has been deleted!");
    }



    public static void main(String[] args) {

        boolean exit = false;

        while (!exit) {
            System.out.println("\nChoose op:");
            System.out.println("1. Add book");
            System.out.println("2. Show books");
            System.out.println("3. Add reader");
            System.out.println("4. Show readers");
            System.out.println("5. Borrow book");
            System.out.println("6. Return book");
            System.out.println("7. Delete book");
            System.out.println("8. Delete reader");
            System.out.println("9. Exit");

            int op = inp.nextInt();
            inp.nextLine();

            switch (op) {
                case 1:
                    addBook();
                    break;
                case 2:
                    showBooks();
                    break;
                case 3:
                    addReader();
                    break;
                case 4:
                    showReaders();
                    break;
                case 5:
                    borrowBook();
                    break;
                case 6:
                    returnBook();
                    break;
                case 7:
                    deleteBook();
                    break;
                case 8:
                    deleteReader();
                    break;
                case 9:
                    exit = true;
                    break;
                default:
                    System.out.println("Err!");
                    break;
            }
        }
    }
}

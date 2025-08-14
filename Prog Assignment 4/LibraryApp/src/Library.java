import java.awt.print.Book;
import java.util.Library;

public class Library public class Library {
    private Book[] books;
    private int count;

    public Library(int capacity) {
        books = new Book[capacity];
        count = 0;
    }

    public void addBook(Book book) {
        if (count < books.length) {
            books[count++] = book;
            System.out.println("Book added successfully!");
        } else {
            System.out.println("Library is full. Cannot add more books.");
        }
    }


    public void searchBook(String title) {
        boolean found = false;
        for (Book b : books) {
            if (b != null && b.getTitle().equalsIgnoreCase(title)) {
                b.displayBookInfo();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Book not found.");
        }
    }

    public void displayAllBooks() {
        System.out.println("\t=== Library Report ===");
        if (count == 0) {
            System.out.println("No books in the library.");
            return;
        }
        for (Book b : books) {
            if (books != null) {
                books.displayBookInfo();
                System.out.println("-----------------------");
            }

        }

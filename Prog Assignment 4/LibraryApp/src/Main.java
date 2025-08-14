//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayList;
public class LibraryBooks {
    private String title;
    private String author;
    private String isbn;
    private boolean available;

    public  Books(String title, String author, String isbn, boolean available) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.available = available;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public boolean isAvailable() { return available; }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void displayBookInfo() {
        System.out.println("Title: " + title +
                " | Author: " + author +
                " | ISBN: " + isbn +
                " | Available: " + (available ? "Yes" : "No"));
    }
}

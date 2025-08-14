

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library(50);
        int choice;

         {
            System.out.println("\n=== Library Menu ===");
            System.out.println("1. Add Fiction Book");
            System.out.println("2. Add Non-Fiction Book");
            System.out.println("3. Search Book");
            System.out.println("4. Display All Books");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                sc.next();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter title: ");
                    String fTitle = sc.nextLine();
                    System.out.print("Enter author: ");
                    String fAuthor = sc.nextLine();
                    System.out.print("Enter ISBN: ");
                    String fIsbn = sc.nextLine();
                    System.out.print("Enter genre: ");
                    String genre = sc.nextLine();
                    library.addBook(new FictionBook(fTitle, fAuthor, fIsbn, true, genre));
                    break;

                case 2:
                    System.out.print("Enter title: ");
                    String nfTitle = sc.nextLine();
                    System.out.print("Enter author: ");
                    String nfAuthor = sc.nextLine();
                    System.out.print("Enter ISBN: ");
                    String nfIsbn = sc.nextLine();
                    System.out.print("Enter subject: ");
                    String subject = sc.nextLine();
                    library.addBook(new NonFictionBook(nfTitle, nfAuthor, nfIsbn, true, subject));
                    break;

                case 3:
                    System.out.print("Enter title to search: ");
                    String searchTitle = sc.nextLine();
                    library.searchBook(searchTitle);
                    break;

                case 4:
                    library.displayAllBooks();
                    break;

                case 5:
                    System.out.println("Thank you for using the library system. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please select an option between 1 and 5.");
            }
        } while (choice != 5);

        sc.close();
    }
}

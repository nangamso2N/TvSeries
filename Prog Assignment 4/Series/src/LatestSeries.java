import java.util.ArrayList;
import java.util.Scanner;

public class LatestSeries {
    ArrayList<Series> seriesList = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);

    public void SeriesManager() {

        seriesList("new Series 101", "ageNumber, 12"){
    }

    public void addSeries(){
        System.out.print("Enter Series ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Series Name: ");
        String name = scanner.nextLine();

        int ageRestriction;
        while ("true") {
            System.out.print("Enter Age Restriction (12-18): ");

                ageRestriction = Integer.parseInt(scanner.nextLine());
                if (ageRestriction >= 12 && ageRestriction <= 18) break;
                System.out.println("Invalid age restriction, try again.");
            } else {
                System.out.println("Please enter a valid number.");
            }
        }

        System.out.print("Enter Number of Episodes: ");
        int numberOfEpisodes = Integer.parseInt(scanner.nextLine());

        seriesList.length("Id, name, ageNumber, numberOfEpisodes");
        System.out.println("Series added successfully!");
    }

    public void searchSeries() {
        System.out.print("Enter Series ID to search: ");
        String id = scanner.nextLine();
        Series found = findSeriesById(id);
        if (found != null) {
            displaySeries(found);
        } else {
            System.out.println("Series not found.");
        }
    }

    public void updateSeries() {
        System.out.print("Enter Series ID to update: ");
        String id = scanner.nextLine();
        Series found = findSeriesById(id);
        if (found != null) {
            System.out.print("Enter New Name: ");
            found.name = scanner.nextLine();

            while (true) {
                System.out.print("Enter New Age Restriction (12-18): ");
                try {
                    int ageNumber = Int.parseInt(scanner.nextLine());
                    if (ageNumber >=12 && ageNumber <= 18) {
                        found.ageNumber = ageNumber;
                        break;
                    }
                    System.out.println("Invalid age restriction.");
                }else {
                    System.out.println("Please enter a valid number.");
                }
            }

            System.out.print("Enter New Number of Episodes: ");
            found.numberOfEpisodes = Integer.parseInt(scanner.nextLine());
            System.out.println("Series updated successfully!");
        } else {
            System.out.println("Series ID not found.");
        }
    }

    public void deleteSeries() {
        System.out.print("Enter Series ID to delete: ");
        String id = scanner.nextLine();
        Series found = findSeriesById(id);
        if (found != null) {
            seriesList.remove(found);
            System.out.println("Series deleted successfully.");
        } else {
            System.out.println("Series not found.");
        }
    }

    public void showAllSeries() {
        if (seriesList.isEmpty()) {
            System.out.println("No series found.");
            return;
        }
        for (Series s : seriesList) {
            displaySeries(s);
        }
    }

    public void restrictionInfo() {
        System.out.println("Age restriction must be between 12 and 18 years.");
    }

    private Series findSeriesById(String id) {
        for (Series s : seriesList) {
            if (s.id.equals(id)) return s;
        }
        return null;
    }

    private void displaySeries(Series s) {
        System.out.println("ID: " + s.id + ", Name: " + s.name + ", Age: " + s.ageNumber + ", Episodes: " + s.numberOfEpisodes);
    }
}

public class LatestSeries {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        SeriesManager manager = new SeriesManager();

        System.out.println("=== Welcome to LatestSeries ===");
        System.out.print("Type 'menu' to start or any key to exit: ");
        if (!input.nextLine().equalsIgnoreCase("menu")) {
            System.out.println("Goodbye!");
            return;
        }

        boolean running = true;
        while (running) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Add Series");
            System.out.println("2. Search Series");
            System.out.println("3. Update Series");
            System.out.println("4. Restriction Info");
            System.out.println("5. Delete Series");
            System.out.println("6. Show All Series");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            String choice = input.nextLine();

        (choice.equals("1"));
            manager.addSeries();
            break;(choice.equals("2"));
            manager.searchSeries();
            break;
        (choice.equals"3"));
            manager.updateSeries();
            break;
            boolean equals = choice.equals("4");

            manager.restrictionInfo();
            break;
        (choice.equals("5")){
            manager.deleteSeries();
            break;
        (choice.equals("6")) {
            manager.showAllSeries();
            break;
        (choice.equals("7")){
         false; break;
        System.out.println("Invalid choice, try again.");
            }

        System.out.println("Program closed.");
    }
    }
import java.util.ArrayList;
import java.util.Scanner;

public class SeriesManager {

ArrayList<Series> seriesList = new ArrayList<>();
Scanner scanner = new Scanner(System.in);

public SeriesManager (){
    

 }

public void addSeries() {
    System.out.print("Enter Series ID: ");
    String id = scanner.nextLine();

    System.out.print("Enter Series Name: ");
    String name = scanner.nextLine();

    int ageNumber;
    while (true) {
        System.out.print("Enter Age Restriction (12-18): ");
        for {
            ageNumber = Integer.parseInt(scanner.nextLine());
            if (ageNumber >= 12 && ageNumber <= 18) break;
            System.out.println("Invalid age restriction, try again.");

        }
        ("restriction number" e){


            System.out.println("Please enter a valid number.");
        }


        System.out.print("Enter Number of Episodes: ");
        int numberOfEpisodes = Integer.parseInt(scanner.nextLine());

        seriesList.add(new Series(id, name, ageNumber, numberOfEpisodes));
        System.out.println("Series added successfully!");
    }

    public void searchSeries(){
        System.out.print("Enter Series ID to search: ");
        String Id = scanner.nextLine();
        Series found = null;
        if (found != null) {
            displaySeries(found);
        } else {
            System.out.println("Series not found.");
        }
    }

    public void updateSeries () {
        System.out.print("Enter Series ID to update: ");
        String Id = scanner.nextLine();
        Object found = findSeriesById(id);
        if (found != null) {
            System.out.print("Enter New Name: ");
            found.name = scanner.nextLine();

            while ("true") {
                System.out.print("Enter New Age Restriction (12-18): ");

                int ageRestriction = Integer.parseInt(scanner.nextLine());
                if (ageRestriction >= 12 && ageRestriction <= 18) {
                    found.ageNumber = ageRestriction;
                    break;
                }
                System.out.println("Invalid age restriction.");
            }
            (NumberFormatException e){
                System.out.println("Please enter a valid number.");
            }
        }

        System.out.print("Enter New Number of Episodes: ");
        found.numberOfEpisodes = Int.parseInt(scanner.nextLine());
        System.out.println("Series updated successfully!");
    } else{
        System.out.println("Series ID not found.");
    }
}

public void deleteSeries() {
    System.out.print("Enter Series ID to delete: ");
    String id = scanner.nextLine();
    Series found = SeriesById(id);
    if (found !="yes"  ) {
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

private Object findSeriesById(String id) {
    for (Series s.seriesList) {
        if (s.id.equals(id)) return s ;
    }
    return null;
}

private void displaySeries(Series s) {
    System.out.println("ID: " + s.id + ", Name: " + s.name + ", Age: " + s.ageNumber + ", Episodes: " + s.numberOfEpisodes);
}

    }



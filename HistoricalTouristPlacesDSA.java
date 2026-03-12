import java.util.*;

// Class to store tourist place details
class TouristPlace {
    int id;
    String name;
    String location;
    int year;
    double rating;

    TouristPlace(int id, String name, String location, int year, double rating) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.year = year;
        this.rating = rating;
    }

    void display() {
        System.out.println("ID       : " + id);
        System.out.println("Name     : " + name);
        System.out.println("Location : " + location);
        System.out.println("Built In : " + year);
        System.out.println("Rating   : " + rating);
        System.out.println("-----------------------------");
    }
}

public class HistoricalTouristPlacesDSA {
    static ArrayList<TouristPlace> places = new ArrayList<>();
    static Stack<String> recentlyViewed = new Stack<>();
    static Scanner sc = new Scanner(System.in);

    // Add place
    static void addPlace() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Place Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Location: ");
        String location = sc.nextLine();

        System.out.print("Enter Year of Construction: ");
        int year = sc.nextInt();

        System.out.print("Enter Rating: ");
        double rating = sc.nextDouble();

        places.add(new TouristPlace(id, name, location, year, rating));
        System.out.println("Historical tourist place added successfully.\n");
    }

    // Display all places
    static void displayPlaces() {
        if (places.isEmpty()) {
            System.out.println("No places available.\n");
            return;
        }

        System.out.println("\n--- Historical Tourist Places ---");
        for (TouristPlace p : places) {
            p.display();
        }
    }

    // Search by name
    static void searchPlace() {
        if (places.isEmpty()) {
            System.out.println("No places available.\n");
            return;
        }

        sc.nextLine();
        System.out.print("Enter place name to search: ");
        String searchName = sc.nextLine();

        boolean found = false;
        for (TouristPlace p : places) {
            if (p.name.equalsIgnoreCase(searchName)) {
                System.out.println("\nPlace Found:");
                p.display();
                recentlyViewed.push(p.name);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Place not found.\n");
        }
    }

    // Sort by name
    static void sortByName() {
        if (places.isEmpty()) {
            System.out.println("No places available.\n");
            return;
        }

        places.sort(Comparator.comparing(p -> p.name.toLowerCase()));
        System.out.println("Places sorted by name successfully.\n");
    }

    // Sort by rating
    static void sortByRating() {
        if (places.isEmpty()) {
            System.out.println("No places available.\n");
            return;
        }

        places.sort((a, b) -> Double.compare(b.rating, a.rating));
        System.out.println("Places sorted by rating successfully.\n");
    }

    // Delete place by ID
    static void deletePlace() {
        if (places.isEmpty()) {
            System.out.println("No places available.\n");
            return;
        }

        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();

        Iterator<TouristPlace> it = places.iterator();
        boolean found = false;

        while (it.hasNext()) {
            TouristPlace p = it.next();
            if (p.id == id) {
                it.remove();
                found = true;
                System.out.println("Place deleted successfully.\n");
                break;
            }
        }

        if (!found) {
            System.out.println("Place with given ID not found.\n");
        }
    }

    // Show recently viewed places using stack
    static void showRecentlyViewed() {
        if (recentlyViewed.isEmpty()) {
            System.out.println("No recently viewed places.\n");
            return;
        }

        System.out.println("\n--- Recently Viewed Places ---");
        for (int i = recentlyViewed.size() - 1; i >= 0; i--) {
            System.out.println(recentlyViewed.get(i));
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Sample data
        places.add(new TouristPlace(1, "Taj Mahal", "Agra", 1632, 4.9));
        places.add(new TouristPlace(2, "Charminar", "Hyderabad", 1591, 4.7));
        places.add(new TouristPlace(3, "Qutub Minar", "Delhi", 1193, 4.8));
        places.add(new TouristPlace(4, "Hampi", "Karnataka", 1336, 4.6));

        int choice;

        do {
            System.out.println("===== Historical Tourist Places Management =====");
            System.out.println("1. Add Place");
            System.out.println("2. Display All Places");
            System.out.println("3. Search Place by Name");
            System.out.println("4. Sort Places by Name");
            System.out.println("5. Sort Places by Rating");
            System.out.println("6. Delete Place by ID");
            System.out.println("7. Show Recently Viewed Places");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addPlace();
                    break;
                case 2:
                    displayPlaces();
                    break;
                case 3:
                    searchPlace();
                    break;
                case 4:
                    sortByName();
                    break;
                case 5:
                    sortByRating();
                    break;
                case 6:
                    deletePlace();
                    break;
                case 7:
                    showRecentlyViewed();
                    break;
                case 8:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice.\n");
            }
        } while (choice != 8);
    }
}
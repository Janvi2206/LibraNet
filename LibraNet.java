import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;
import java.text.SimpleDateFormat;

//The main class for the LibraNet library management system
//This class handles user interaction via a console menu and manages the collection of library items

public class LibraNet {

    //this is a list to hold all the library items
    private static List<LibraryItem> libraryItems = new ArrayList<>();

    //scanner to read user input from the console
    private static Scanner scanner = new Scanner(System.in);

    //constant date format to ensure consistent display of dates
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("MMM dd, yyyy HH:mm:ss");
    
    //static constant to ensure consistent table formatting
    private static final int DAYS_BORROWED_COLUMN_WIDTH = 15;
    
    public static void main(String[] args) {

        // Initialize the library with sample data
        initializeLibrary();

        int choice;
        // Start a loop that will continue until the user chooses to exit
        do {
            showMenu();
            choice = getUserChoice();

            switch (choice) {
                case 1:
                    listAllItems();
                    break;
                case 2:
                    borrowItem();
                    break;
                case 3:
                    returnItem();
                    break;
                case 4:
                    calculateFine();
                    break;
                case 5:
                    testSpecializedBehaviors();
                    break;
                case 6:
                    System.out.println("Exiting LibraNet. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            System.out.println();
        } while (choice != 6);
    }

    
    //Initializes the library with a few sample items of different types
    private static void initializeLibrary() {
        libraryItems.add(new Book("The Great Gatsby", "F. Scott Fitzgerald", 180));
        libraryItems.add(new Audiobook("Dune", "Frank Herbert", 850));
        libraryItems.add(new EMagazine("National Geographic", "Various", 256));
        libraryItems.add(new Book("1984", "George Orwell", 328));
        libraryItems.add(new Audiobook("The Hobbit", "J.R.R. Tolkien", 680));
    }

    //Displays the main menu options to the user
    private static void showMenu() {
        System.out.println("--- LibraNet Manual Testing Menu ---");
        System.out.println("1. List all library items");
        System.out.println("2. Borrow an item");
        System.out.println("3. Return an item");
        System.out.println("4. Calculate fine for an overdue item");
        System.out.println("5. Test specialized behaviors");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    //Gets a valid integer choice from the user
    private static int getUserChoice() {
        while (!scanner.hasNextInt()) {
            System.out.println("That's not a valid number. Please enter a number from the menu.");
            scanner.next(); // Clear the invalid input from the scanner
        }
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character
        return choice;
    }

    //Lists all items in the library in a clean, formatted table
    private static void listAllItems() {
        if (libraryItems.isEmpty()) {
            System.out.println("The library is currently empty.");
            return;
        }

        System.out.println("--- Library Catalog ---");

        // Print the table header with the "Days Borrowed" column
        System.out.printf("%-4s | %-12s | %-20s | %-20s | %-10s | %-25s | %-25s | %-" + DAYS_BORROWED_COLUMN_WIDTH + "s%n",
                "ID", "Type", "Title", "Author", "Status", "Borrowed Date", "Returned Date", "Days Borrowed");
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------------");

        // Loop through each item and print its details as a table row
        for (LibraryItem item : libraryItems) {
            String type;
            // Determine the type of the item to display in the table
            if (item instanceof Book) {
                type = "Book";
            } else if (item instanceof Audiobook) {
                type = "Audiobook";
            } else if (item instanceof EMagazine) {
                type = "E-Magazine";
            } else {
                type = "Unknown";
            }

            // Determine and format the status and dates for display
            String status;
            // Check if the item is an EMagazine and is archived before allowing borrow
            if (item instanceof EMagazine && ((EMagazine) item).checkIfArchived()) {
                 status = "Archived";
            }
            else {
                 status = item.checkAvailability() ? "Available" : "Borrowed";
            }

            String borrowedDate = item.getBorrowedDate() == null ? "N/A" : DATE_FORMAT.format(item.getBorrowedDate());
            String returnedDate = item.getReturnedDate() == null ? "N/A" : DATE_FORMAT.format(item.getReturnedDate());
            
            String daysBorrowed = "N/A";
            if (!item.checkAvailability()) {
                daysBorrowed = String.valueOf(item.getDaysBorrowed());
            }

            // Print the formatted row
            System.out.printf("%-4d | %-12s | %-20s | %-20s | %-10s | %-25s | %-25s | %-" + DAYS_BORROWED_COLUMN_WIDTH + "s%n",
                    item.getId(),
                    type,
                    item.getTitle(),
                    item.getAuthor(),
                    status,
                    borrowedDate,
                    returnedDate,
                    daysBorrowed);
        }
    }

    //handles the process of borrowing a library item
    private static void borrowItem() {
        System.out.print("Enter the ID of the item you want to borrow: ");
        try {
            int itemId = scanner.nextInt();
            scanner.nextLine(); // Consume the newline
            LibraryItem item = findItemById(itemId);
            if (item != null) {

                // Check if the item is an EMagazine and is archived before allowing borrow
                if (item instanceof EMagazine && ((EMagazine) item).checkIfArchived()) {
                     System.out.println("Error: The e-magazine '" + item.getTitle() + "' is archived and cannot be borrowed.");
                }
                else if (item.checkAvailability()) {
                    item.borrow();
                } else {
                    System.out.println("Error: The item '" + item.getTitle() + "' is already borrowed.");
                }
            } else {
                System.out.println("Error: Item with ID " + itemId + " not found.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a numeric ID.");
            scanner.nextLine(); // Clear the invalid input
        }
    }

    //Handles the process of returning a library item
    private static void returnItem() {
        System.out.print("Enter the ID of the item you want to return: ");
        try {
            int itemId = scanner.nextInt();
            scanner.nextLine();
            LibraryItem item = findItemById(itemId);
            if (item != null) {
                if (!item.checkAvailability()) {
                    item.returnItem();
                    System.out.println("Returned on: " + new Date());
                } else {
                    System.out.println("Error: The item '" + item.getTitle() + "' is not currently borrowed.");
                }
            } else {
                System.out.println("Error: Item with ID " + itemId + " not found.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a numeric ID.");
            scanner.nextLine(); // Clear the invalid input
        }
    }

    //Calculates and displays the fine for an overdue item
    private static void calculateFine() {
        System.out.print("Enter the ID of the item to calculate the fine for: ");
        try {
            int itemId = scanner.nextInt();
            scanner.nextLine();
            LibraryItem item = findItemById(itemId);
            if (item != null) {
                if (!item.checkAvailability()) {
                    long daysBorrowed = item.getDaysBorrowed();

                    System.out.println("Item has been borrowed for " + daysBorrowed + " days.");
                    double fine = item.calculateFine((int) daysBorrowed);
                    if (fine > 0) {
                        System.out.println("The fine for '" + item.getTitle() + "' is " + String.format("%.2f", fine) + " rs.");
                    } else {
                        System.out.println("No fine. The item is not overdue.");
                    }
                } else {
                    System.out.println("Error: Cannot calculate a fine for an item that is not currently borrowed.");
                }
            } else {
                System.out.println("Error: Item with ID " + itemId + " not found.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input or item not borrowed. Please try again.");
            scanner.nextLine(); // Clear the invalid input
        }
    }

    //Tests the specialized behavior of a selected item (e.g., playing an audiobook)
    private static void testSpecializedBehaviors() {
        System.out.print("Enter the ID of the item you want to test: ");
        try {
            int itemId = scanner.nextInt();
            scanner.nextLine(); 
            LibraryItem item = findItemById(itemId);

            if (item != null) {
                System.out.println("--- Testing Specialized Behavior for ID: " + itemId + " ---");
                if (item instanceof Book) {
                    Book book = (Book) item;
                    System.out.println("Book: " + book.getTitle() + " has " + book.getPageCount() + " pages.");
                } else if (item instanceof Audiobook) {
                    Audiobook audiobook = (Audiobook) item;
                    System.out.println("Audiobook: " + audiobook.getTitle() + " has a duration of " + audiobook.getPlaybackDuration() + " minutes.");
                    System.out.print("Do you want to play this audiobook? (Y/N): ");
                    String playChoice = scanner.nextLine().trim().toUpperCase();
                    if (playChoice.equals("Y")) {
                        audiobook.play();
                    } else {
                        System.out.println("Playback skipped.");
                    }
                } else if (item instanceof EMagazine) {
                    EMagazine emagazine = (EMagazine) item;
                    System.out.println("E-magazine: " + emagazine.getTitle() + " is Issue #" + emagazine.getIssueNumber() + ".");
                    emagazine.archiveIssue();
                }
            } else {
                System.out.println("Error: Item with ID " + itemId + " not found.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a numeric ID.");
            scanner.nextLine(); // Clear the invalid input
        }
    }

    /**
     * Finds a LibraryItem in the list by its ID
     * @param id The ID of the item to find.
     * @return The LibraryItem object if found, otherwise null
     */
    private static LibraryItem findItemById(int id) {
        for (LibraryItem item : libraryItems) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }
}

import java.util.Date; //imports the date from java util package
import java.util.concurrent.TimeUnit;

//this file contains a LibraryItem class and serves as a base class for all the different items in the system

public abstract class LibraryItem { // declaring an abstract class

    private static int nextId = 1;
    private int id;
    private String title;
    private String author;
    private boolean isAvailable;
    private Date borrowedDate;
    private Date returnedDate;
    private static final double FINE_PER_DAY = 10.0;
    private static final int BORROW_LIMIT_DAYS = 7;

    public LibraryItem(String title, String author) { // it is a constructor and it called by the constructors of its
                                                        // subclasses to initlaize the common fields
        this.id = nextId++;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
        this.borrowedDate = null;
        this.returnedDate = null;
    }

    //these are getters, they are accessor methods and they prevent other classes from directly modifying the item's data
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    //public method to return the availability status
    public boolean checkAvailability() {
        return isAvailable;
    }

    //Handles the logic for borrowing an item
    public void borrow() {
        if (isAvailable) {
            this.isAvailable = false;
            this.borrowedDate = new Date();
            System.out.println("Borrowed on: " + this.borrowedDate);
        } else {
            System.out.println("The item is not available for borrowing.");
        }
    }

    //This method handles the logic for returning an item 
    public void returnItem() {
        if (!isAvailable) {
            this.isAvailable = true;
            this.returnedDate = new Date(); // Set returned date
            this.borrowedDate = null; // Clear borrowed date
        } else {
            System.out.println("The item is not currently borrowed.");
        }
    }


    //provides public access to getBorrowedDate and getReturnedDate fileds
    public Date getBorrowedDate() {
        return borrowedDate;
    }

    public Date getReturnedDate() {
        return returnedDate;
    }

    public long getDaysBorrowed() {
        if (borrowedDate != null) {
            long diffInMillies = new Date().getTime() - borrowedDate.getTime();
            return TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
        }
        return 0;
    }

    //calculates fine for an overdue item only
    public double calculateFine(int daysBorrowed) {
        if (daysBorrowed > BORROW_LIMIT_DAYS) {
            return (daysBorrowed - BORROW_LIMIT_DAYS) * FINE_PER_DAY;
        }
        return 0;
    }


    //This method provides a custom string representation of the LibraryItem object
    @Override
    public String toString() {
        return "ID: " + id + ", Title: " + title + ", Author: " + author + ", Status: "
                + (isAvailable ? "Available" : "Borrowed");
    }
}

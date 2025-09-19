//Represents a Book, extending the common LibraryItem base class
//This class adds the specialized behavior of having a page count

public class Book extends LibraryItem {

    //This private field stores the number of pages
    private final int pageCount;

    public Book(String title, String author, int pageCount) {
        // This calls the constructor of the parent class (LibraryItem) to set the common properties like title, author, and ID
        super(title, author);

        //sets the page count for this specific book
        this.pageCount = pageCount;
    }

    //returns the page count
    public int getPageCount() {
        return pageCount;
    }
}

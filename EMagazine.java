//Represents an EMagazine, extending the common LibraryItem base class
//It adds a specialized issue number and the ability to be archived
 
public class EMagazine extends LibraryItem {

    //This is a property that only E-magazines have
    private final int issueNumber;
    private boolean isArchived;

    public EMagazine(String title, String author, int issueNumber) {

        // This calls the constructor of the parent class (LibraryItem) to set up the common properties like title, author, and ID
        super(title, author);
        this.issueNumber = issueNumber;
        this.isArchived = false; // E-magazine is not archived by default
    }

    //Gets the issue number of the e-magazine
    public int getIssueNumber() {
        return issueNumber;
    }

    public void archiveIssue() {

        //This is the specific code for what happens when we "archive" an e-magazine
        this.isArchived = true;
        System.out.println("Archiving Issue #" + issueNumber + " of: " + getTitle());
        // In a real system, this would move the item to an archive collection
    }
    
    //Checks if the e-magazine is archived
    public boolean checkIfArchived() {
        return isArchived;
    }
}

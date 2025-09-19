//Represents an Audiobook, extending LibraryItem and implementing the Playable interface
//It adds a specialized playback duration and the behavior of being playable

public class Audiobook extends LibraryItem implements Playable {

    //It stores how long the audio lasts. The 'final' keyword means this value is set once and cannot be changed
    private final int playbackDurationMinutes;

    public Audiobook(String title, String author, int playbackDurationMinutes) {
        // This line calls the constructor of the parent class (LibraryItem) to set up the common properties like title, author, and ID
        // It's a key part of how inheritance works
        super(title, author);

        //this will set the playback duration for this audiobook
        this.playbackDurationMinutes = playbackDurationMinutes;
    }

    //returns the playback duration of the audio
    public int getPlaybackDuration() {
        return playbackDurationMinutes;
    }

    //Implements the Playable interface
    //This method contains the specific behavior for what happens when we "play" an audiobook
    @Override
    public void play() {
        System.out.println("Now playing: " + getTitle());
    }
}

package midia;

public class Movie extends Midia {
    private int duration;

    public Movie(String title, String genre, String author, int duration, int year, int review) {
        super(title, genre, author, year, review);
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
}


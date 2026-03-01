package midia;

public class Midia {
    private String title;
    private String genre;
    private String author;
    private int year;
    private int review;

    public Midia(String title, String genre, String author, int year, int review) {
        this.title = title;
        this.genre = genre;
        this.author = author;
        this.year = year;
        this.review = review;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getReview() {
        return review;
    }

    public void setReview(int review) {
        this.review = review;
    }

}

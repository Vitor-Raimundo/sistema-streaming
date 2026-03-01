package midia;

public class Series extends Midia {
    private int temp;

    public Series(String title, String genre, String author, int temp, int year, int review) {
        super(title, genre, author, year, review);
        this.temp = temp;
    }

    public int getTemp() {
        return temp;
    }

    public void setTemp(int temp) {
        this.temp = temp;
    }
}

package D1E1;

public interface Borrowable {
    String getDetails();

    void borrowItem(Reader reader);
    void returnItem(Reader reader);
}
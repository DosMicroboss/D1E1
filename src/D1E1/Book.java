package D1E1;

public class Book implements Borrowable {
    private int id;
    private String title;
    private String author;
    private String isbn;
    private boolean isBorrowed = false;
    private int qty;

    public Book(int id, String title, String author, String isbn, int qty) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.qty = qty;
    }

    public String getTitle(){
        return title;
    }

    public int getId() {
        return id;
    }

    @Override
    public String getDetails() {
        return "Book: " + title + ", Author: " + author + ", ISBN: " + isbn + ", QTY: " + qty + "id: " + id;
    }

    @Override
    public void borrowItem(Reader reader) {
        if (qty>0) {
            qty--;
            isBorrowed = true;
            System.out.println(reader.getName() + " borrowed a book: " + title);
        } else {
            System.out.println("We haven't this book yet.");
        }
    }

    @Override
    public void returnItem(Reader reader) {
            qty++;
            System.out.println(reader.getName() + " returned a book : " + title);
    }
}

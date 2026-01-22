package D1E1;

import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Book> items = new ArrayList<>();
    private List<Reader> readers = new ArrayList<>();

    public void addItem(Book item) {
        items.add(item);
    }

    public void deleteBook(Book item) {
        items.remove(item);
    }

    public void registerReader(Reader reader) {
        readers.add(reader);
    }

    public void deleteReader(Reader reader) {
        readers.remove(reader);
    }

    public Book findBookById(int id) {
        for (Book b : items) {
            if (b.getId() == id) {
                return b;
            }
        }
        return null;
    }

    public Reader findReaderById(int id) {
        for (Reader r : readers) {
            if (r.getReaderId() == id) {
                return r;
            }
        }
        return null;
    }

    public void showAllItems() {
        for (Book item : items) {
            System.out.println(item.getDetails());
        }
    }

    public void showAllReaders() {
        for (Reader r : readers) {
            System.out.println(r);
        }
    }

    public List<Book> getItems() {
        return items;
    }

    public List<Reader> getReaders() {
        return readers;
    }
}

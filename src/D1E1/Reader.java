package D1E1;

public class Reader {
    private String name;
    private int readerId;

    public Reader(String name, int readerId) {
        this.name = name;
        this.readerId = readerId;
    }

    public String getName() {
        return name;
    }
    public int getReaderId() {
        return readerId;
    }

    @Override
    public String toString() {
        return "Reader: " + name + ", ID: " + readerId;
    }
}
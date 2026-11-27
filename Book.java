public class Book extends LibraryItem implements Borrowable {

    public Book(String id, String title, String author) {
        super(id, title, author);
    }

    @Override
    public String getType() {
        return "BOOK";
    }

    @Override
    public int getFinePerDay() {
        return 2;
    }
}

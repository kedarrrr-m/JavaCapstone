public class ReferenceBook extends LibraryItem {

    public ReferenceBook(String id, String title, String author) {
        super(id, title, author);
    }

    @Override
    public String getType() {
        return "REFERENCE";
    }
}

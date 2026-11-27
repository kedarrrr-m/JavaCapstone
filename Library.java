import java.util.*;

public class Library implements Admin {
    private Map<String, LibraryItem> items;
    private Map<String, Member> members;

    public Library() {
        items = new TreeMap<>();
        members = new HashMap<>();
    }

    @Override
    public void addItem(LibraryItem item) {
        items.put(item.getId(), item);
    }

    @Override
    public void addMember(Member member) {
        members.put(member.getId(), member);
    }

    @Override
    public List<LibraryItem> inventory() {
        return new ArrayList<>(items.values());
    }

    @Override
    public String statusOf(LibraryItem item) {
        if (!(item instanceof Borrowable)) {
            return "NOT_BORROWABLE";
        }
        return "AVAILABLE";
    }
}

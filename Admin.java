import java.util.*;

public interface Admin {
    void addItem(LibraryItem item);

    void addMember(Member member);

    List<LibraryItem> inventory();

    String statusOf(LibraryItem item);
}

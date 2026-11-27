import java.util.*;

public interface Admin {
    void addItem(LibraryItem item);

    void addMember(Member member);

    int borrow(String memberId, String itemId);

    int returnItem(String itemId);

    List<LibraryItem> inventory();

    String statusOf(LibraryItem item);
}

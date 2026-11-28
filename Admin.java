import java.util.*;

public interface Admin {
    void addItem(LibraryItem item);

    void addMember(Member member);

    int borrow(String memberId, String itemId) throws LibraryException;

    int returnItem(String itemId) throws LibraryException;

    int advance(int days);

    int getToday();

    List<LibraryItem> inventory();

    String statusOf(LibraryItem item);
}

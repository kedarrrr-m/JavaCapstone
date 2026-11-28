import java.util.*;

public interface Admin {
    void addItem(LibraryItem item);

    void addMember(Member member);

    int borrow(String memberId, String itemId) throws LibraryException;

    int returnItem(String itemId) throws LibraryException;

    int advance(int days);

    int getToday();

    List<LibraryItem> search(String text);

    List<Loan> loans(String memberId) throws LibraryException;

    List<Loan> overdue();

    List<LibraryItem> inventory();

    String statusOf(LibraryItem item);
}

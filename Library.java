import java.util.*;

public class Library implements Admin {
    private Map<String, LibraryItem> items;
    private Map<String, Member> members;
    private Map<String, Loan> activeLoans;
    private int today;

    public Library() {
        items = new TreeMap<>();
        members = new HashMap<>();
        activeLoans = new HashMap<>();
        today = 0;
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
    public int borrow(String memberId, String itemId)
            throws MemberNotFoundException, ItemNotFoundException,
                   ItemNotAvailableException, BorrowLimitExceededException {
        Member member = members.get(memberId);
        if (member == null) {
            throw new MemberNotFoundException(memberId);
        }
        LibraryItem item = items.get(itemId);
        if (item == null) {
            throw new ItemNotFoundException(itemId);
        }
        if (!(item instanceof Borrowable)) {
            throw new ItemNotAvailableException(itemId + " cannot be borrowed");
        }
        if (activeLoans.containsKey(itemId)) {
            throw new ItemNotAvailableException(itemId + " is on loan");
        }
        if (countLoans(member) >= member.getMaxItems()) {
            throw new BorrowLimitExceededException(memberId, member.getMaxItems());
        }

        int dueDay = member.calculateDueDay(today);
        int finePerDay = ((Borrowable) item).getFinePerDay();
        activeLoans.put(itemId, new Loan(item, member, dueDay, finePerDay));
        return dueDay;
    }

    @Override
    public int returnItem(String itemId) throws ItemNotFoundException, ItemNotOnLoanException {
        if (!items.containsKey(itemId)) {
            throw new ItemNotFoundException(itemId);
        }
        if (!activeLoans.containsKey(itemId)) {
            throw new ItemNotOnLoanException(itemId);
        }
        Loan loan = activeLoans.remove(itemId);
        return loan.calculateFine(today);
    }

    @Override
    public int advance(int days) {
        today = today + days;
        return today;
    }

    @Override
    public int getToday() {
        return today;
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
        Loan loan = activeLoans.get(item.getId());
        if (loan == null) {
            return "AVAILABLE";
        }
        return "ON_LOAN|" + loan.getMember().getId();
    }

    private int countLoans(Member member) {
        int count = 0;
        for (Loan loan : activeLoans.values()) {
            if (loan.getMember().getId().equals(member.getId())) {
                count++;
            }
        }
        return count;
    }
}

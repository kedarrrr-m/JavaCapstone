public class Loan {
    private LibraryItem item;
    private Member member;
    private int dueDay;
    private int finePerDay;

    public Loan(LibraryItem item, Member member, int dueDay, int finePerDay) {
        this.item = item;
        this.member = member;
        this.dueDay = dueDay;
        this.finePerDay = finePerDay;
    }

    public LibraryItem getItem() {
        return item;
    }

    public Member getMember() {
        return member;
    }

    public int getDueDay() {
        return dueDay;
    }

    public int daysLate(int today) {
        if (today > dueDay) {
            return today - dueDay;
        }
        return 0;
    }

    public int calculateFine(int today) {
        return daysLate(today) * finePerDay;
    }
}

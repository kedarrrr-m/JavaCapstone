public abstract class Member {
    private String id;
    private String name;
    private int maxItems;
    private int loanPeriod;

    public Member(String id, String name, int maxItems, int loanPeriod) {
        this.id = id;
        this.name = name;
        this.maxItems = maxItems;
        this.loanPeriod = loanPeriod;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getMaxItems() {
        return maxItems;
    }

    public int getLoanPeriod() {
        return loanPeriod;
    }

    public int calculateDueDay(int borrowDay) {
        return borrowDay + loanPeriod;
    }
}

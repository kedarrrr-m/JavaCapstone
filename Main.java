import java.util.*;
public class Main {

    public static void main(String[] args) {
        Admin admin = new Library();
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            try {
                System.out.println(execute(admin, line));
            } catch (LibraryException e) {
                System.out.println("ERROR " + e.getMessage());
            }
        }
        sc.close();
    }

    private static String execute(Admin admin, String line) throws LibraryException {
        String[] parts = line.split("\\|");
        switch (parts[0]) {
            case "ADD_BOOK":
                admin.addItem(new Book(parts[1], parts[2], parts[3]));
                return "OK";

            case "ADD_MAGAZINE":
                admin.addItem(new Magazine(parts[1], parts[2], parts[3]));
                return "OK";

            case "ADD_REFERENCE":
                admin.addItem(new ReferenceBook(parts[1], parts[2], parts[3]));
                return "OK";

            case "ADD_MEMBER":
                Member member;
                switch (parts[3]) {
                    case "STUDENT":
                        member = new Student(parts[1], parts[2]);
                        break;
                    case "STAFF":
                        member = new Staff(parts[1], parts[2]);
                        break;
                    case "FACULTY":
                        member = new Faculty(parts[1], parts[2]);
                        break;
                    default:
                        return "ERROR unknown member type " + parts[3];
                }
                admin.addMember(member);
                return "OK";

            case "BORROW":
                int dueDay = admin.borrow(parts[1], parts[2]);
                return "OK due on day " + dueDay;

            case "RETURN":
                int fine = admin.returnItem(parts[1]);
                return "OK fine " + fine;

            case "ADVANCE":
                int day = admin.advance(Integer.parseInt(parts[1]));
                return "OK today is day " + day;

            case "SEARCH":
                List<String> found = new ArrayList<>();
                for (LibraryItem item : admin.search(parts[1])) {
                    found.add(item.getId() + "|" + item.getType() + "|" + item.getTitle());
                }
                return formatReport(found);

            case "LOANS":
                List<String> memberLoans = new ArrayList<>();
                for (Loan loan : admin.loans(parts[1])) {
                    memberLoans.add(loan.getItem().getId() + "|" + loan.getItem().getTitle() + "|" + loan.getDueDay());
                }
                return formatReport(memberLoans);

            case "OVERDUE":
                List<String> late = new ArrayList<>();
                int today = admin.getToday();
                for (Loan loan : admin.overdue()) {
                    late.add(loan.getItem().getId() + "|" + loan.getMember().getId() + "|"
                            + loan.daysLate(today) + "|" + loan.calculateFine(today));
                }
                return formatReport(late);

            case "INVENTORY":
                List<String> lines = new ArrayList<>();
                for (LibraryItem item : admin.inventory()) {
                    lines.add(item.getId() + "|" + item.getType() + "|" + admin.statusOf(item));
                }
                return formatReport(lines);

            default:
                return "ERROR unknown command " + parts[0];
        }
    }

    private static String formatReport(List<String> lines) {
        if (lines.isEmpty()) {
            return "NONE";
        }
        return String.join(System.lineSeparator(), lines);
    }
}

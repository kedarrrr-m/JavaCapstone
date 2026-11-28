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
            String result = execute(admin, line);
            if (result != null) {
                System.out.println(result);
            }
        }
        sc.close();
    }

    private static String execute(Admin admin, String line) {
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
                if (dueDay == -1) {
                    return null;
                }
                return "OK due on day " + dueDay;

            case "RETURN":
                int fine = admin.returnItem(parts[1]);
                if (fine == -1) {
                    return null;
                }
                return "OK fine " + fine;

            case "ADVANCE":
                int day = admin.advance(Integer.parseInt(parts[1]));
                return "OK today is day " + day;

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

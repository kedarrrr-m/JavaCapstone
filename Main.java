public class Main {

    public static void main(String[] args) {
        Book book = new Book("B", "CPH", "Antii smth");
        Magazine magazine = new Magazine("M", "Manorama", "My answer in krillion");
        ReferenceBook reference = new ReferenceBook("R", "OSTEP", "ARPACCI");

        System.out.println(book.getAuthor() + " " + book.getId() + " " + book.getType() + " fine per day: " + book.getFinePerDay());
        System.out.println(magazine.getTitle() + " " + magazine.getId() + " " + magazine.getType() + " fine per day: " + magazine.getFinePerDay());
        System.out.println(reference.getAuthor() + " " + reference.getId() + " " + reference.getType() + " borrowable: " + (reference instanceof Borrowable));

        Student student = new Student("S", "panish");
        Staff staff = new Staff("ST", "va");
        Faculty faculty = new Faculty("F", "siri mohana");

        System.out.println(student.getName() + " " + student.getId() + " max items: " + student.getMaxItems() + ", loan period: " + student.getLoanPeriod());
        System.out.println(staff.getName() + " " + staff.getId() + " max items: " + staff.getMaxItems() + ", loan period: " + staff.getLoanPeriod());
        System.out.println(faculty.getName() + " " + faculty.getId() + " max items: " + faculty.getMaxItems() + ", loan period: " + faculty.getLoanPeriod());
    }
}

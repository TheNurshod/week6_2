public class LibraryCheck {
    public static void main(String[] args) {
        System.out.println("   Library Management System   \n");

        Librarian librarian = new Librarian("Anvar", 311548, 25);
        Member member = new Member("Laziz", 268454, 25);
        Guest guest = new Guest("Aziz", 3001, 26);

        librarian.displayInfo();
        librarian.addBook("Java Programming");
        librarian.issueBook("Java Programming", "Rashid");

        System.out.println();

        member.displayInfo();
        member.borrowBook("Java Programming");
        member.viewBorrowedBooks();
        member.returnBook("Java Programming");

        System.out.println();

        guest.displayInfo();
        guest.viewCatalog();
    }
}
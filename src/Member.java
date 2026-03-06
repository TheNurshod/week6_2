class Member extends Person {
    private String[] borrowedBooks = new String[5];
    private int bookCount = 0;

    public Member(String name, int ID, int age) {
        super(name, ID, age);
    }

    public void borrowBook(String bookName) {
        if (bookCount < borrowedBooks.length) {
            borrowedBooks[bookCount] = bookName;
            bookCount++;
            System.out.println(name + " borrowed book: " + bookName);
        } else {
            System.out.println("Limit reached");
        }
    }

    public void returnBook(String bookName) {
        for (int i = 0; i < bookCount; i++) {
            if (borrowedBooks[i].equals(bookName)) {
                borrowedBooks[i] = borrowedBooks[bookCount - 1];
                borrowedBooks[bookCount - 1] = null;
                bookCount--;
                System.out.println(name + " returned book: " + bookName);
                return;
            }
        }
        System.out.println("Book not found in list!");
    }

    public void viewBorrowedBooks() {
        System.out.println(name + "'s borrowed books:");
        for (int i = 0; i < bookCount; i++) {
            System.out.println("- " + borrowedBooks[i]);
        }
    }
}

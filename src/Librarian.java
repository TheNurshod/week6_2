class Librarian extends Person {
    public Librarian(String name, int ID, int age) {
        super(name, ID, age);
    }

    public void addBook(String bookName) {
        System.out.println(name + " added  " + bookName);
    }

    public void removeBook(String bookName) {
        System.out.println(name + " removed  " + bookName);
    }

    public void issueBook(String bookName, String memberName) {
        System.out.println(name + " issued '" + bookName + "' to " + memberName);
    }
}
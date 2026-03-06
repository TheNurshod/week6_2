class Book extends Product {
    private String author;
    private String ISBN;

    public Book(int productID, String name, double price, String author, String ISBN) {
        super(productID, name, price);
        this.author = author;
        this.ISBN = ISBN;
    }

    public void getAuthorInfo() {
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + ISBN);
    }

    @Override
    public void displayProductDetails() {
        super.displayProductDetails();
        getAuthorInfo();
    }
}

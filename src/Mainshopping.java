public class MainShopping {
    public static void main(String[] args) {
        System.out.println("=== Online Shopping System ===\n");

        Electronics laptop = new Electronics(1001, "Laptop ", 845, "2 Years", "TechBrand");
        Clothing tshirt = new Clothing(2001, "Shirt", 24, "L", "Blue");
        Book javaBook = new Book(3001, "Java Programming", 54, "MHrDev", "84534233865421654");

        System.out.println("Electronics Product:");
        laptop.displayProductDetails();

        System.out.println("\nClothing Product:");
        tshirt.displayProductDetails();
        tshirt.checkSizeAvailability();

        System.out.println("\nBook Product:");
        javaBook.displayProductDetails();
    }
}
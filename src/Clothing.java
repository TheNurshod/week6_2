class Clothing extends Product {
    private String size;
    private String color;

    public Clothing(int productID, String name, double price, String size, String color) {
        super(productID, name, price);
        this.size = size;
        this.color = color;
    }

    public void checkSizeAvailability() {
        System.out.println("Checking availability for size: " + size);
        System.out.println("Color: " + color);
        if (size.equals("M") || size.equals("L")) {
            System.out.println("Size " + size + " is available!");
        } else {
            System.out.println("Size " + size + " might be out of stock.");
        }
    }

    @Override
    public void displayProductDetails() {
        super.displayProductDetails();
        System.out.println("Size: " + size);
        System.out.println("Color: " + color);
    }
}
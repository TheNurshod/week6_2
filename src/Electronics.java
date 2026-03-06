class Electronics extends Product {
    private String warranty;
    private String brand;

    public Electronics(int productID, String name, double price, String warranty, String brand) {
        super(productID, name, price);
        this.warranty = warranty;
        this.brand = brand;
    }

    public void getWarrantyDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Warranty: " + warranty);
    }


    public void displayProductDetails() {
        super.displayProductDetails();
        getWarrantyDetails();
    }
}
class Guest extends Person {
    public Guest(String name, int ID, int age) {
        super(name, ID, age);
    }

    public void viewCatalog() {
        System.out.println(name + " is viewing the catalog");
    }
}
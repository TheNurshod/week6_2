public class MainEmployee {
    public static void main(String[] args) {
        System.out.println("     Employee Management System   \n");

        Manager manager = new Manager("Sardor", 101, 75000);
        Developer developer = new Developer("Aziz", 102, 65000);
        Intern intern = new Intern("Wax", 103, 30000);

        manager.displayInfo();
        manager.assignTask("Implement login ", "diyorr");
        manager.approveLeave("Nafisa");

        System.out.println();

        developer.displayInfo();
        developer.writeCode("E-commerce Platform");
        developer.fixBug("buggg");

        System.out.println();

        intern.displayInfo();
        intern.attendTraining("Java Advanced Course");
        intern.submitReport("Monthly Report");
    }
}
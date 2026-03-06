class Developer extends Employee {
    public Developer(String name, int employeeID, double salary) {
        super(name, employeeID, salary);
    }

    public void writeCode(String projectName) {
        System.out.println(name + " is writing code for project called " + projectName);
    }

    public void fixBug(String bugId) {
        System.out.println(name + " fixed bug--" + bugId);
    }
}
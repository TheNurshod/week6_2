class Intern extends Employee {
    public Intern(String name, int employeeID, double salary) {
        super(name, employeeID, salary);
    }

    public void attendTraining(String trainingName) {
        System.out.println(name + " is attending training " + trainingName);
    }

    public void submitReport(String reportName) {
        System.out.println(name + " submitted report " + reportName);
    }
}
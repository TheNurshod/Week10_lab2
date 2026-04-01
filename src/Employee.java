public abstract class Employee {
    String name;
    String id;

    public Employee(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public abstract double calculateMonthlySalary() throws InvalidSalaryException;

    public double printPaySlip() {
        try {
            double salary = calculateMonthlySalary();
            System.out.println("Employee: " + name + " (ID: " + id + ")");
            System.out.println("Monthly Salary: " + salary);
            return salary;
        } catch (InvalidSalaryException e) {
            System.out.println("Error for " + name + ": " + e.getMessage());
            return 0;
        }
    }
}
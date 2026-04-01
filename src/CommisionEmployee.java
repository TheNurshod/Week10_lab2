public class CommissionEmployee extends Employee {
    double baseSalary;
    double salesAmount;
    double commissionRate;

    public CommissionEmployee(String name, String id, double baseSalary, double salesAmount, double commissionRate) {
        super(name, id);
        this.baseSalary = baseSalary;
        this.salesAmount = salesAmount;
        this.commissionRate = commissionRate;
    }

    public double calculateMonthlySalary() throws InvalidSalaryException {
        if (commissionRate < 0 || commissionRate > 1) {
            throw new InvalidSalaryException("Commission rate must be between 0 and 1");
        }
        if (baseSalary < 0 || salesAmount < 0) {
            throw new InvalidSalaryException("Base salary and sales amount must be non-negative");
        }
        return baseSalary + (salesAmount * commissionRate);
    }
}
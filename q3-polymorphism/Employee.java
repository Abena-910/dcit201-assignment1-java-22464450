//Name:Esther Darko
//ID: 22464450
//question 3: Polymorphism
public class Employee {

    private final String staffID;
    private final String name;
    private final double monthlySalary;

    public Employee(String staffID, String name, double monthlySalary) {
        this.staffID = staffID;
        this.name = name;
        this.monthlySalary = monthlySalary;
    }

    public String getStaffID() {
        return staffID;
    }

    public String getName() {
        return name;
    }

    public double calculatePay() {
        return monthlySalary;
    }

    public String role() {
        return "Salaried";
    }

    @Override
    public String toString() {
        return "ID: " + staffID
                + " | Name: " + name
                + " | Role: " + role()
                + " | Pay: GHS "
                + String.format("%.2f", calculatePay());
    }
}
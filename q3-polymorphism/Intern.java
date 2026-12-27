public class Intern extends Employee {

    public Intern(String staffID, String name) {
        super(staffID, name, 1200.00);
    }

    @Override
    public double calculatePay() {
        return super.calculatePay();
    }

    @Override
    public String role() {
        return "Intern";
    }
}
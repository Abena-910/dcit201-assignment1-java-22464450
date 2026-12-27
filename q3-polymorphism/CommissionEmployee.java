//Name:Esther Darko
//ID: 22464450
//question 3: Polymorphism
public class CommissionEmployee extends Employee {

    private double sales;
    private double commissionRate;

    public CommissionEmployee(String staffID, String name,
                              double baseSalary, double sales,
                              double commissionRate) {

        super(staffID, name, baseSalary);
        this.sales = sales;
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + (sales * commissionRate);
    }

    @Override
    public String role() {
        return "Commission";
    }

    public double getSales() {
        return sales;
    }
}
//Name:Esther Darko
//ID: 22464450
//question 3: Polymorphism
public class Payroll {

    // Calculate total pay for all employees
    public static double totalPayroll(Employee[] staff) {

        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    // Calculate 10% bonus for all employees
    public static double calculateBonus(Employee[] staff) {

        double totalBonus = 0;

        for (Employee employee : staff) {
            totalBonus += employee.calculatePay() * 0.10;
        }

        return totalBonus;
    }

    // Describe each employee
    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {
            return e.getName() + " worked "
                    + hourly.getHoursWorked() + " hours.";

        } else if (e instanceof CommissionEmployee commission) {
            return e.getName() + " made sales of GHS "
                    + commission.getSales();

        } else if (e instanceof Intern) {
            return e.getName() + " receives a fixed stipend.";

        } else {
            return e.getName() + " receives a monthly salary.";
        }
    }
}
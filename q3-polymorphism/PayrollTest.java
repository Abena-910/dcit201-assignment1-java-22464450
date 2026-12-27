//Name:Esther Darko
//ID: 22464450
//question 3: Polymorphism
public class PayrollTest {

    public static void main(String[] args) {

        // Create employees
        Employee[] staff = {

            new Employee("ST001", "Ama Mensah", 5000),

            new HourlyEmployee("ST002", "Kofi Mensah", 20, 180),

            new CommissionEmployee("ST003", "Akosua Owusu",
                    2000, 10000, 0.05),

            new Intern("ST004", "Yaw Boateng")
        };

        // Display employee details
        System.out.println("===== STAFF PAYROLL =====");

        for (Employee employee : staff) {

            System.out.println(employee);

            System.out.println(Payroll.describe(employee));

            System.out.println("-------------------------");
        }

        // Display total payroll
        System.out.println("Total Payroll: GHS "
                + String.format("%.2f", Payroll.totalPayroll(staff)));

        // Display total bonus
        System.out.println("Total Bonus: GHS "
                + String.format("%.2f", Payroll.calculateBonus(staff)));
    }
}
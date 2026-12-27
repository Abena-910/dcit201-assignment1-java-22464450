//Name:Esther Darko
//ID: 22464450
//question 3: Polymorphism
public class HourlyEmployee extends Employee {

    private double hourlyRate;
    private int hoursWorked;

    public HourlyEmployee(String staffID, String name,
                          double hourlyRate, int hoursWorked) {

        super(staffID, name, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay() {

        if (hoursWorked <= 160) {
            return hourlyRate * hoursWorked;
        } else {
            return (160 * hourlyRate)
                    + ((hoursWorked - 160) * hourlyRate * 1.5);
        }
    }

    @Override
    public String role() {
        return "Hourly";
    }

    public int getHoursWorked() {
        return hoursWorked;
    }
}
//Name:Esther Darko
//ID: 22464450
//question 2: Inheritance
public class VehicleTest {

    public static void main(String[] args) {

        // Create one of each vehicle type
        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5.00),

            new Trotro("GR-2345-24", 18, 3.00, "Legon - Madina"),

            new Taxi("GR-3456-24", 10.00, true),

            new IntercityBus("GR-4567-24", 45, 20.00, "STC"),

            new VipBus("GR-5678-24", 30, 30.00, "VIP Jeoun", true)
        };

        // Display details and fares
        for (Vehicle vehicle : vehicles) {

            System.out.println("----------------------------");

            System.out.println(vehicle.getDetails());

            System.out.println("Fare for 20 km: GHS "
                    + String.format("%.2f", vehicle.calculateFare(20)));
        }
    }
}
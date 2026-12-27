//Name:Esther Darko
//ID: 22464450
//question 4: Abstraction
public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        // Valid SMS
        service.add(new SmsNotification(
                "0241234567",
                "Your examination timetable is now available."
        ));

        // Invalid SMS
        service.add(new SmsNotification(
                "12345",
                "This is an invalid phone number."
        ));

        // SMS longer than 160 characters
        service.add(new SmsNotification(
                "0551234567",
                "Dear student, please be informed that the department "
                + "has scheduled an important academic meeting. "
                + "All students are expected to attend this meeting "
                + "because important information will be discussed."
        ));

        // Valid email
        service.add(new EmailNotification(
                "student@gmail.com",
                "Your assignment results are ready."
        ));

        // Invalid email
        service.add(new EmailNotification(
                "studentgmail.com",
                "This email address is invalid."
        ));

        // Valid app notification
        service.add(new AppNotification(
                "tok_123456789",
                "Welcome to the student notification service."
        ));

        // Display notifications
        System.out.println("===== NOTIFICATION TEST =====");

        double totalCost = service.sendAll();

        System.out.println("-----------------------------");

        System.out.println("Total Notification Cost: GHS "
                + String.format("%.2f", totalCost));

        // Schedule notifications
        System.out.println("\n===== SCHEDULED NOTIFICATIONS =====");

        service.scheduleAll("2026-12-28 10:00 AM");
    }
}
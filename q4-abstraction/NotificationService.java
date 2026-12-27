//Name:Esther Darko
//ID: 22464450
//question 4: Abstraction
import java.util.ArrayList; 
import java.util.List;

public class NotificationService {

    private List<Notification> notifications;

    public NotificationService() {
        notifications = new ArrayList<>();
    }

    // Add notification
    public void add(Notification n) {
        notifications.add(n);
    }

    // Send all notifications
    public double sendAll() {

        double totalCost = 0;

        for (Notification n : notifications) {

            System.out.println(n.send());

            if (n.isValidRecipient()) {
                totalCost += n.getCost();
            }
        }

        return totalCost;
    }

    // Schedule valid notifications
    public void scheduleAll(String dateTime) {

        for (Notification n : notifications) {

            if (n.isValidRecipient() && n instanceof Schedulable) {

                Schedulable scheduled = (Schedulable) n;

                System.out.println(scheduled.schedule(dateTime));
            }
        }
    }
}
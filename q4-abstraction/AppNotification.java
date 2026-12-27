//Name:Esther Darko
//ID: 22464450
//question 4: Abstraction
public class AppNotification extends Notification implements Schedulable {

    public AppNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "App Push";
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public boolean isValidRecipient() {

        String recipient = getRecipient();

        return recipient.startsWith("tok_")
                && recipient.length() >= 12;
    }

    @Override
    public String schedule(String dateTime) {
        return "App notification scheduled for " + dateTime
                + " to " + getRecipient();
    }
}
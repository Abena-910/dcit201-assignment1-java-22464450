//Name:Esther Darko
//ID: 22464450
//question 4: Abstraction
public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public boolean isValidRecipient() {

        String recipient = getRecipient();

        int atPosition = recipient.indexOf("@");

        return atPosition > 0
                && recipient.indexOf(".", atPosition) > atPosition + 1
                && recipient.indexOf(".", atPosition) < recipient.length() - 1;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email scheduled for " + dateTime
                + " to " + getRecipient();
    }
}
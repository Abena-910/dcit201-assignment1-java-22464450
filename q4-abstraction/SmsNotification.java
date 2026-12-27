//Name:Esther Darko
//ID: 22464450
//question 4: Abstraction
public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public double getCost() {
        int length = getMessage().length();

        if (length == 0) {
            return 0;
        }

        return Math.ceil(length / 160.0) * 0.05;
    }

    @Override
    public boolean isValidRecipient() {

        String recipient = getRecipient();

        return recipient.matches("0[0-9]{9}");
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS scheduled for " + dateTime
                + " to " + getRecipient();
    }
}
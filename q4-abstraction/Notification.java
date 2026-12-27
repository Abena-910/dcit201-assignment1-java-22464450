//Name:Esther Darko
//ID: 22464450
//question 4: Abstraction
public abstract class Notification {

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract double getCost();

    // Check whether recipient is valid
    public boolean isValidRecipient() {
        return false;
    }

    // Send notification
    public final String send() {

        if (!isValidRecipient()) {
            return "Failed: Invalid recipient for " + getChannel();
        }

        String shortMessage = message;

        if (message.length() > 40) {
            shortMessage = message.substring(0, 40) + "...";
        }

        return "Channel: " + getChannel()
                + " | Recipient: " + recipient
                + " | Message: " + shortMessage
                + " | Cost: GHS " + String.format("%.2f", getCost());
    }
}
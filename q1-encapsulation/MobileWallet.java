//Name:Esther Darko
//ID: 22464450
//question 1: Encapsulation
public class MobileWallet {

    private String ownerName;
    private String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.0;

    public MobileWallet(String ownerName, String phoneNumber, String pin) {

        if (phoneNumber == null || !phoneNumber.matches("0[0-9]{9}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }

        if (pin == null || !pin.matches("[0-9]{4}")) {
            throw new IllegalArgumentException("PIN must contain exactly 4 digits");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    public boolean deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return false;
        }

        balance += amount;
        transactionCount++;

        System.out.println("Deposit successful.");
        return true;
    }

    public boolean withdraw(double amount, String enteredPin) {

        if (!pin.equals(enteredPin)) {
            System.out.println("Wrong PIN.");
            return false;
        }

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return false;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return false;
        }

        if (withdrawnToday + amount > DAILY_LIMIT) {
            System.out.println("Daily withdrawal limit exceeded.");
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        System.out.println("Withdrawal successful.");
        return true;
    }

    public boolean transfer(MobileWallet to, double amount, String enteredPin) {

        if (to == null || to == this) {
            System.out.println("Invalid receiver.");
            return false;
        }

        if (!pin.equals(enteredPin)) {
            System.out.println("Wrong PIN.");
            return false;
        }

        if (amount <= 0) {
            System.out.println("Invalid transfer amount.");
            return false;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return false;
        }

        if (withdrawnToday + amount > DAILY_LIMIT) {
            System.out.println("Daily withdrawal limit exceeded.");
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;

        to.balance += amount;
        to.transactionCount++;

        System.out.println("Transfer successful.");
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {

        if (!pin.equals(oldPin)) {
            System.out.println("Incorrect old PIN.");
            return false;
        }

        if (newPin == null || !newPin.matches("[0-9]{4}")) {
            System.out.println("New PIN must contain 4 digits.");
            return false;
        }

        pin = newPin;

        System.out.println("PIN changed successfully.");
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "**"
                + phoneNumber.substring(7);
    }

    @Override
    public String toString() {

        return "Owner: " + ownerName
                + " | Phone: " + getMaskedPhone()
                + " | Balance: GHS "
                + String.format("%.2f", balance);
    }
}
//Name:Esther Darko
//ID: 22464450
//question 1: Encapsulation
public class WalletTest {

    public static void main(String[] args) {

        // Create two wallets
        MobileWallet wallet1 =
                new MobileWallet("Ama Mensah", "0241234567", "1234");

        MobileWallet wallet2 =
                new MobileWallet("Kofi Mensah", "0551234567", "5678");

        System.out.println("===== MOBILE MONEY TEST =====");

        // Valid deposit
        wallet1.deposit(10000);

        // Invalid deposit
        wallet1.deposit(-200);

        // Withdrawal with wrong PIN
        wallet1.withdraw(500, "1111");

        // Successful withdrawal
        wallet1.withdraw(1000, "1234");

        // Transfer between wallets
        wallet1.transfer(wallet2, 1500, "1234");

        // Withdrawal larger than balance
        wallet1.withdraw(10000, "1234");

        // Withdrawal that breaks daily limit
        wallet1.withdraw(3000, "1234");
        wallet1.withdraw(2500, "1234"); // This should fail due to daily limit

        // Change PIN
        wallet1.changePin("1234", "4321");

        // Try invalid phone number
        try {
            MobileWallet wallet3 =
                    new MobileWallet("Yaw Mensah", "123456", "2222");

        } catch (IllegalArgumentException e) {
            System.out.println("Caught error: " + e.getMessage());
        }

        // Print both wallets
        System.out.println("\n===== FINAL WALLET DETAILS =====");

        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("\nWallet 1 transactions: "
                + wallet1.getTransactionCount());

        System.out.println("Wallet 2 transactions: "
                + wallet2.getTransactionCount());
    }
}

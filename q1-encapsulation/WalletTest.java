/*
Name: Basky Somaila
Student ID: 22484674
Question 1: Encapsulation
*/

public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet ama = new MoMoWallet(
                "Ama Mensah", "0241234567", "1234");

        MoMoWallet kofi = new MoMoWallet(
                "Kofi Asante", "0559876543", "5678");

        System.out.println("=== MOBILE MONEY WALLET TEST ===");

        // Test 1: Valid deposit
        System.out.println("Valid deposit: " + ama.deposit(7000));

        // Test 2: Invalid deposit
        System.out.println("Invalid deposit: " + ama.deposit(-100));

        // Test 3: Wrong PIN
        System.out.println("Wrong PIN: " + ama.withdraw(500, "9999"));

        // Test 4: Successful withdrawal
        System.out.println("Successful withdrawal: "
                + ama.withdraw(1000, "1234"));

        // Test 5: Transfer
        System.out.println("Transfer: "
                + ama.transfer(kofi, 500, "1234"));

        // Test 6: Withdrawal larger than balance
        System.out.println("Insufficient balance: "
                + ama.withdraw(10000, "1234"));

        // Test 7: Daily limit exceeded
        System.out.println("Daily limit exceeded: "
                + ama.withdraw(4000, "1234"));

        // Test 8: Change PIN
        System.out.println("PIN changed: "
                + ama.changePin("1234", "4321"));

        // Test 9: Invalid phone number
        try {
            MoMoWallet invalid = new MoMoWallet(
                    "Invalid User", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        // Print final wallet information
        System.out.println("\n=== FINAL WALLET DETAILS ===");
        System.out.println(ama);
        System.out.println(kofi);
    }
}
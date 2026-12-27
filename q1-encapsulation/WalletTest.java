// Name: Sodojie Morrin Damekie  ID: 22481020  Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0559876543", "4321");

        System.out.println("Deposit 8000: " + ama.deposit(8000));
        System.out.println("Deposit -50: " + ama.deposit(-50));
        System.out.println("Wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer 300: " + ama.transfer(kofi, 300, "1234"));
        System.out.println("Transfer to self: " + ama.transfer(ama, 10, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 10, "1234"));
        System.out.println("Over balance: " + ama.withdraw(10000, "1234"));
        System.out.println("Over daily limit: " + ama.withdraw(4500, "1234"));
        System.out.println("Wrong old PIN: " + ama.changePin("0000", "5678"));
        System.out.println("Short new PIN: " + ama.changePin("1234", "56"));
        System.out.println("Change PIN: " + ama.changePin("1234", "5678"));
        System.out.println("Ama transactions: " + ama.getTransactionCount());

        try {
            new MoMoWallet("Esi", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println(ama);
        System.out.println(kofi);
    }
}
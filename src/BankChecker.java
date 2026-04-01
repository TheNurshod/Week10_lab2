public class BankChecker {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(500.00);

        System.out.println("Balance: $" + String.format("%.2f", account.getBalance()));

        try {
            account.withdraw(200.00);
            account.withdraw(400.00);
            account.withdraw(100.00);
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }
    }
}
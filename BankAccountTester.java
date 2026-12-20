public class BankAccountTester {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Orion He", "25007539", 1000.00);
        account.displayBalance();

        account.deposit(500.00);
        account.withdraw(300.00);
        account.displayBalance();

        account.withdraw(2000.00);
    }
}

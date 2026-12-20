public class BankAccount {
    private String name;
    private String icPassport;
    private double balance;

    public BankAccount(String name, String icPassport, double deposit) {
        this.name = name;
        this.icPassport = icPassport;
        this.balance = deposit;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: RM" + amount);
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: RM" + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    public void displayBalance() {
        System.out.println("Account Holder: " + name);
        System.out.println("IC / Passport Number: " + icPassport);
        System.out.println("Current Balance: RM" + balance);
    }
}

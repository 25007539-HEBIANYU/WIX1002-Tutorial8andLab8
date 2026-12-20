public class PaymentTester {
    public static void main(String[] args) {
        Payment cash = new Payment(50.00);
        cash.displayPayment();

        Payment cheque = new Payment(180.50, "CHQ123456");
        cheque.displayPayment();

        Payment card = new Payment(240.00, "Orion He", "Visa", "12/28", "123");
        card.displayPayment();

        Payment overload = new Payment(0);
        overload.payment(99.90);
        overload.payment(300.00, "CHQ654321");
        overload.payment(500.00, "Amy", "Mastercard", "06/27", "456");
        overload.displayPayment();
    }
}

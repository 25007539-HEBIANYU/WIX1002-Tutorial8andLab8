public class Payment {
    private double amount;
    private String chequeNo;
    private String cardHolder;
    private String cardType;
    private String expirationDate;
    private String validationCode;
    private String paymentType;

    public Payment(double amount) {
        this.amount = amount;
        this.paymentType = "Cash";
    }

    public Payment(double amount, String chequeNo) {
        this.amount = amount;
        this.chequeNo = chequeNo;
        this.paymentType = "Cheque";
    }

    public Payment(double amount, String cardHolder, String cardType, String expirationDate, String validationCode) {
        this.amount = amount;
        this.cardHolder = cardHolder;
        this.cardType = cardType;
        this.expirationDate = expirationDate;
        this.validationCode = validationCode;
        this.paymentType = "Credit Card";
    }

    public void payment(double amount) {
        this.amount = amount;
        this.chequeNo = null;
        this.cardHolder = null;
        this.cardType = null;
        this.expirationDate = null;
        this.validationCode = null;
        this.paymentType = "Cash";
    }

    public void payment(double amount, String chequeNo) {
        this.amount = amount;
        this.chequeNo = chequeNo;
        this.cardHolder = null;
        this.cardType = null;
        this.expirationDate = null;
        this.validationCode = null;
        this.paymentType = "Cheque";
    }

    public void payment(double amount, String cardHolder, String cardType, String expirationDate, String validationCode) {
        this.amount = amount;
        this.chequeNo = null;
        this.cardHolder = cardHolder;
        this.cardType = cardType;
        this.expirationDate = expirationDate;
        this.validationCode = validationCode;
        this.paymentType = "Credit Card";
    }

    public void displayPayment() {
        System.out.println("Payment Type: " + paymentType);
        System.out.println("Amount: RM" + amount);
        if (chequeNo != null) {
            System.out.println("Cheque Number: " + chequeNo);
        }
        if (cardHolder != null) {
            System.out.println("Card Holder: " + cardHolder);
            System.out.println("Card Type: " + cardType);
            System.out.println("Expiration Date: " + expirationDate);
            System.out.println("Validation Code: " + validationCode);
        }
        System.out.println();
    }
}

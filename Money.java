public class Money {
    private int cents;

    public Money(double amount) {
        int rawCents = (int) Math.round(amount * 100);
        this.cents = (int) Math.round(rawCents / 5.0) * 5;
    }

    private Money(int cents, boolean internal) {
        this.cents = cents;
    }

    public Money add(Money other) {
        return new Money(this.cents + other.cents, true);
    }

    public Money subtract(Money other) {
        return new Money(this.cents - other.cents, true);
    }

    public double getAmount() {
        return cents / 100.0;
    }

    public void displayBreakdown() {
        int remainder = cents;
        int[] noteValues = {10000, 5000, 1000, 500, 100};
        String[] noteNames = {"RM100 note", "RM50 note", "RM10 note", "RM5 note", "RM1 note"};
        int[] coinValues = {50, 20, 10, 5};
        String[] coinNames = {"50 cent coin", "20 cent coin", "10 cent coin", "5 cent coin"};

        System.out.println("Amount: RM" + String.format("%.2f", getAmount()));
        for (int i = 0; i < noteValues.length; i++) {
            int count = remainder / noteValues[i];
            remainder = remainder % noteValues[i];
            System.out.println(noteNames[i] + ": " + count);
        }
        for (int i = 0; i < coinValues.length; i++) {
            int count = remainder / coinValues[i];
            remainder = remainder % coinValues[i];
            System.out.println(coinNames[i] + ": " + count);
        }
        System.out.println();
    }
}

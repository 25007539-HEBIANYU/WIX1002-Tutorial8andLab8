public class Digit {
    private int number;

    public Digit(int number) {
        this.number = number;
    }

    public int digitMultiplication() {
        int product = 1;
        int n = number;
        if (n == 0) {
            return 0;
        }
        while (n > 0) {
            product = product * (n % 10);
            n = n / 10;
        }
        return product;
    }

    public void displayDigitMultiplication() {
        System.out.println("Number: " + number);
        System.out.println("Digit Multiplication: " + digitMultiplication());
    }
}

import java.util.Scanner;

public class Fraction {
    private int numerator;
    private int denominator;

    public void input() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter numerator: ");
        numerator = scanner.nextInt();
        System.out.print("Enter denominator: ");
        denominator = scanner.nextInt();
    }

    public int getNumerator() {
        return numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    public void setNumerator(int numerator) {
        this.numerator = numerator;
    }

    public void setDenominator(int denominator) {
        this.denominator = denominator;
    }

    private int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public void displayReduced() {
        int g = gcd(numerator, denominator);
        int reducedNumerator = numerator / g;
        int reducedDenominator = denominator / g;
        System.out.println("Fraction: " + numerator + "/" + denominator);
        System.out.println("Reduced to lowest terms: " + reducedNumerator + "/" + reducedDenominator);
    }
}

public class MoneyTester {
    public static void main(String[] args) {
        Money m1 = new Money(10.11);
        System.out.println("Original 10.11:");
        m1.displayBreakdown();

        Money m2 = new Money(10.14);
        System.out.println("Original 10.14:");
        m2.displayBreakdown();

        Money m3 = new Money(10.19);
        System.out.println("Original 10.19:");
        m3.displayBreakdown();

        Money sum = m1.add(m2);
        System.out.println("m1 + m2:");
        sum.displayBreakdown();

        Money difference = m3.subtract(m1);
        System.out.println("m3 - m1:");
        difference.displayBreakdown();
    }
}

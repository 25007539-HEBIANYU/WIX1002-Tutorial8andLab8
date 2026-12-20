public class NumberTester {
    public static void main(String[] args) {
        Number a = new Number();
        System.out.println("Array a (10 random integers, 0 - 100):");
        a.displayReport();

        Number b = new Number(5);
        System.out.println("Array b (5 random integers, 0 - 100):");
        b.displayReport();

        Number c = new Number(4, 50);
        System.out.println("Array c (4 random integers, 0 - 50):");
        c.displayReport();
    }
}

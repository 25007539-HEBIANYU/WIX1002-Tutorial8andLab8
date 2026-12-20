import java.util.Scanner;

public class WeightCalculator {
    private int age;
    private double height;
    private double recommendWeight;

    public void input() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your age: ");
        age = scanner.nextInt();
        System.out.print("Enter your height (cm): ");
        height = scanner.nextDouble();
    }

    public void calculate() {
        recommendWeight = (height - 100 + age / 10.0) * 0.9;
    }

    public void display() {
        System.out.println("Age: " + age);
        System.out.println("Height: " + height + " cm");
        System.out.println("Recommended Weight: " + recommendWeight + " kg");
    }
}

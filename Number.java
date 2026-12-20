import java.util.Random;

public class Number {
    private int[] arr;

    public Number() {
        arr = new int[10];
        Random random = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(101);
        }
    }

    public Number(int size) {
        arr = new int[size];
        Random random = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(101);
        }
    }

    public Number(int size, int bound) {
        arr = new int[size];
        Random random = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(bound + 1);
        }
    }

    public void displayAll() {
        System.out.print("All items: ");
        for (int n : arr) {
            System.out.print(n + " ");
        }
        System.out.println();
    }

    public void displayEven() {
        System.out.print("Even numbers: ");
        for (int n : arr) {
            if (n % 2 == 0) {
                System.out.print(n + " ");
            }
        }
        System.out.println();
    }

    public void displayPrime() {
        System.out.print("Prime numbers: ");
        for (int n : arr) {
            if (isPrime(n)) {
                System.out.print(n + " ");
            }
        }
        System.out.println();
    }

    private boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public void displayMax() {
        int max = arr[0];
        for (int n : arr) {
            if (n > max) {
                max = n;
            }
        }
        System.out.println("Maximum number: " + max);
    }

    public void displayMin() {
        int min = arr[0];
        for (int n : arr) {
            if (n < min) {
                min = n;
            }
        }
        System.out.println("Minimum number: " + min);
    }

    public void displayAverage() {
        int total = 0;
        for (int n : arr) {
            total += n;
        }
        double average = (double) total / arr.length;
        System.out.println("Average: " + average);
    }

    public void displaySquare() {
        System.out.print("Square numbers: ");
        for (int n : arr) {
            int s = (int) Math.sqrt(n);
            if (s * s == n) {
                System.out.print(n + " ");
            }
        }
        System.out.println();
    }

    public void displayReport() {
        displayAll();
        displayEven();
        displayPrime();
        displayMax();
        displayMin();
        displayAverage();
        displaySquare();
        System.out.println();
    }
}

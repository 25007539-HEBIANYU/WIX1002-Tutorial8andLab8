public class BurgerStall {
    private String stallId;
    private int soldCount;
    private static int totalSold = 0;

    public BurgerStall(String stallId) {
        this.stallId = stallId;
        this.soldCount = 0;
    }

    public void sold(int number) {
        soldCount += number;
        totalSold += number;
    }

    public static int getTotalSold() {
        return totalSold;
    }

    public void displayStall() {
        System.out.println("Stall ID: " + stallId + ", Burgers sold: " + soldCount);
    }

    public static void displayTotal() {
        System.out.println("Total burgers sold in all stalls: " + totalSold);
    }
}

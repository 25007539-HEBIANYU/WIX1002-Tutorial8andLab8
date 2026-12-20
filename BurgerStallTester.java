public class BurgerStallTester {
    public static void main(String[] args) {
        BurgerStall stall1 = new BurgerStall("B01");
        BurgerStall stall2 = new BurgerStall("B02");
        BurgerStall stall3 = new BurgerStall("B03");

        stall1.sold(15);
        stall2.sold(22);
        stall3.sold(18);
        stall1.sold(10);

        stall1.displayStall();
        stall2.displayStall();
        stall3.displayStall();
        BurgerStall.displayTotal();
    }
}

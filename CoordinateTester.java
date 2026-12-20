public class CoordinateTester {
    public static void main(String[] args) {
        Coordinate point1 = new Coordinate();
        point1.displayCoordinate();

        Coordinate point2 = new Coordinate(3.5, 7.2);
        point2.displayCoordinate();

        point2.setX(1.8);
        point2.setY(9.4);
        point2.displayCoordinate();
    }
}

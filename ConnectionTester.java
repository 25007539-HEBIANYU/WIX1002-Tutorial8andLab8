public class ConnectionTester {
    public static void main(String[] args) {
        Connection c1 = new Connection();
        Connection c2 = new Connection();
        Connection c3 = new Connection();
        Connection.display();

        c2.disconnect();
        Connection.display();

        c1.disconnect();
        Connection.display();
    }
}

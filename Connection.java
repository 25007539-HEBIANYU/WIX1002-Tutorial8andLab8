public class Connection {
    private static int connectionCount = 0;

    public Connection() {
        connectionCount++;
    }

    public void disconnect() {
        connectionCount--;
    }

    public static void display() {
        System.out.println("Number of connections to the server: " + connectionCount);
    }
}

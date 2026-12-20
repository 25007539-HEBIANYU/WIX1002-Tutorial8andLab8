public class GameTester {
    public static void main(String[] args) {
        Game player1 = new Game("Player 1");
        Game player2 = new Game("Player 2");
        Game current = player1;

        while (!player1.isWinner() && !player2.isWinner()) {
            int dice = current.move();
            System.out.println(current.getPlayerName() + " rolled " + dice
                    + " - position: " + current.getPosition());
            if (current.isWinner()) {
                System.out.println(current.getPlayerName() + " reaches 100 or more and wins the game!");
                break;
            }
            current = (current == player1) ? player2 : player1;
        }
    }
}

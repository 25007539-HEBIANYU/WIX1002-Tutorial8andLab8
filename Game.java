import java.util.Random;

public class Game {
    private String playerName;
    private int position;
    private Random random = new Random();

    public Game(String playerName) {
        this.playerName = playerName;
        this.position = 0;
    }

    public int move() {
        int dice = random.nextInt(6) + 1;
        position += dice;
        return dice;
    }

    public boolean isWinner() {
        return position >= 100;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getPosition() {
        return position;
    }
}

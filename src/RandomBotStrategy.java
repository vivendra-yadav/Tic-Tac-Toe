// RandomBotStrategy.java
import java.util.Random;

public class RandomBotStrategy implements BotPlayingStrategy {
    private final Random random = new Random();

    @Override
    public int[] decideMove(Board board) {
        int size = board.getSize();
        int r, c;
        do {
            r = random.nextInt(size);
            c = random.nextInt(size);
        } while (!board.isCellEmpty(r, c));
        return new int[]{r, c};
    }
}
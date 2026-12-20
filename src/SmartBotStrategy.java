// SmartBotStrategy.java (picks first available empty cell deterministically - easy to swap with Minimax)
public class SmartBotStrategy implements BotPlayingStrategy {
    @Override
    public int[] decideMove(Board board) {
        int size = board.getSize();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board.isCellEmpty(i, j)) {
                    return new int[]{i, j};
                }
            }
        }
        throw new IllegalStateException("No empty cells left on the board.");
    }
}
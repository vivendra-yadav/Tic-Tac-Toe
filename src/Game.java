import java.util.List;
import java.util.Scanner;
import java.util.Stack;

public class Game {
    private final Board board;
    private final List<Player> players;
    private final WinStrategy winStrategy;
    private final BotPlayingStrategy botStrategy;
    private final Stack<Move> moveHistory;
    private final Scanner scanner;
    private int currentPlayerIndex;

    public Game(int size, List<Player> players, BotPlayingStrategy botStrategy, Scanner scanner) {
        this.board = new Board(size);
        this.players = players;
        this.winStrategy = new WinStrategy(size);
        this.botStrategy = botStrategy;
        this.moveHistory = new Stack<>();
        this.scanner = scanner;
        this.currentPlayerIndex = 0;
    }

    public void start() {
        System.out.println("\nGame Started! Enter row and col (0-indexed), e.g., '0 2'.");
        board.display();

        while (true) {
            Player currentPlayer = players.get(currentPlayerIndex);
            int row, col;

            if (currentPlayer.getType() == PlayerType.BOT) {
                int[] coords = botStrategy.decideMove(board);
                row = coords[0];
                col = coords[1];
                System.out.println(currentPlayer.getName() + " (" + currentPlayer.getSymbol() + ") played: " + row + " " + col);
            } else {
                System.out.print(currentPlayer.getName() + " (" + currentPlayer.getSymbol() + "), enter row and col (or -1 to undo last move): ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input! Please enter numbers only.");
                    scanner.next();
                    continue;
                }
                row = scanner.nextInt();

                if (row == -1) {
                    handleUndo();
                    continue;
                }

                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid column! Please enter two numbers.");
                    scanner.next();
                    continue;
                }
                col = scanner.nextInt();
            }

            if (!board.placeMove(row, col, currentPlayer)) {
                continue;
            }

            Move move = new Move(row, col, currentPlayer);
            moveHistory.push(move);
            board.display();

            if (winStrategy.checkWin(move)) {
                System.out.println("Congratulations! " + currentPlayer.getName() + " (" + currentPlayer.getSymbol() + ") wins!");
                break;
            }

            if (board.isFull()) {
                System.out.println("Game Draw! The board is full.");
                break;
            }

            currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
        }
    }

    private void handleUndo() {
        if (moveHistory.isEmpty()) {
            System.out.println("No moves to undo!");
            return;
        }
        Move lastMove = moveHistory.pop();
        board.undoMove(lastMove.getRow(), lastMove.getCol());
        winStrategy.undoMove(lastMove);
        currentPlayerIndex = (currentPlayerIndex - 1 + players.size()) % players.size();
        System.out.println("Undid move at (" + lastMove.getRow() + ", " + lastMove.getCol() + ").");
        board.display();
    }
}
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WinStrategy {
    private final int size;
    private final List<Map<Character, Integer>> rowCounts;
private final List<Map<Character, Integer>> colCounts;
    private final Map<Character, Integer> leftDiagCount;
    private final Map<Character, Integer> rightDiagCount;

    public WinStrategy(int size) {
        this.size = size;
        this.rowCounts = new ArrayList<>();
        this.colCounts = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            rowCounts.add(new HashMap<>());
            colCounts.add(new HashMap<>());
        }
        this.leftDiagCount = new HashMap<>();
        this.rightDiagCount = new HashMap<>();
    }

    public boolean checkWin(Move move) {
        int r = move.getRow();
        int c = move.getCol();
        char sym = move.getPlayer().getSymbol();

        rowCounts.get(r).put(sym, rowCounts.get(r).getOrDefault(sym, 0) + 1);
        colCounts.get(c).put(sym, colCounts.get(c).getOrDefault(sym, 0) + 1);

        if (r == c) {
            leftDiagCount.put(sym, leftDiagCount.getOrDefault(sym, 0) + 1);
        }
        if (r + c == size - 1) {
            rightDiagCount.put(sym, rightDiagCount.getOrDefault(sym, 0) + 1);
        }

        return rowCounts.get(r).get(sym) == size
                || colCounts.get(c).get(sym) == size
                || (r == c && leftDiagCount.getOrDefault(sym, 0) == size)
                || (r + c == size - 1 && rightDiagCount.getOrDefault(sym, 0) == size);
    }

    public void undoMove(Move move) {
        int r = move.getRow();
        int c = move.getCol();
        char sym = move.getPlayer().getSymbol();

        rowCounts.get(r).put(sym, rowCounts.get(r).get(sym) - 1);
        colCounts.get(c).put(sym, colCounts.get(c).get(sym) - 1);

        if (r == c) {
            leftDiagCount.put(sym, leftDiagCount.get(sym) - 1);
        }
        if (r + c == size - 1) {
            rightDiagCount.put(sym, rightDiagCount.get(sym) - 1);
        }
    }
}

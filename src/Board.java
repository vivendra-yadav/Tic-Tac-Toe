import java.util.ArrayList;
import java.util.List;

public class Board {
    private final int size;
    private final List<List<Cell>> grid;
    private int filledCells = 0;

    public Board(int size) {
        this.size = size;
        this.grid = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            List<Cell> row = new ArrayList<>();
            for (int j = 0; j < size; j++) {
                row.add(new Cell(i, j));
            }
            grid.add(row);
        }
    }

    public int getSize() { return size; }

    public boolean isValidCell(int row, int col) {
        return row >= 0 && row < size && col >= 0 && col < size;
    }

    public boolean isCellEmpty(int row, int col) {
        return isValidCell(row, col) && grid.get(row).get(col).isEmpty();
    }

    public boolean placeMove(int row, int col, Player player) {
        if (!isValidCell(row, col)) {
            System.out.println("Invalid coordinates! Please enter values between 0 and " + (size - 1) + ".");
            return false;
        }
        Cell cell = grid.get(row).get(col);
        if (!cell.isEmpty()) {
            System.out.println("Cell already occupied! Try another move.");
            return false;
        }
        cell.setPlayer(player);
        filledCells++;
        return true;
    }

    public void undoMove(int row, int col) {
        if (isValidCell(row, col) && !grid.get(row).get(col).isEmpty()) {
            grid.get(row).get(col).setPlayer(null);
            filledCells--;
        }
    }

    public boolean isFull() {
        return filledCells == size * size;
    }

    public void display() {
        System.out.println();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid.get(i).get(j).display();
                if (j < size - 1) System.out.print("|");
            }
            System.out.println();
            if (i < size - 1) {
                System.out.println("---+".repeat(size - 1) + "---");
            }
        }
        System.out.println();
    }
}
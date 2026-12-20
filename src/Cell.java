public class Cell {
    private final int row;
    private final int col;
    private Player player;

    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() { return row; }
    public int getCol() { return col; }
    public Player getPlayer() { return player; }
    public void setPlayer(Player player) { this.player = player; }
    public boolean isEmpty() { return this.player == null; }

    public void display() {
        System.out.print(isEmpty() ? " - " : " " + player.getSymbol() + " ");
    }
}
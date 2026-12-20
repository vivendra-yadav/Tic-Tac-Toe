public class Player {
    private final String name;
    private final char symbol;
    private final PlayerType type;

    public Player(String name, char symbol, PlayerType type) {
        this.name = name;
        this.symbol = symbol;
        this.type = type;
    }

    public String getName() { return name; }
    public char getSymbol() { return symbol; }
    public PlayerType getType() { return type; }
}
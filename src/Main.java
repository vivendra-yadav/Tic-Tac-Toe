import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int size = 3;
        while (true) {
            System.out.print("Enter board dimension (minimum 3): ");
            if (scanner.hasNextInt()) {
                size = scanner.nextInt();
                if (size >= 3) break;
            } else {
                scanner.next();
            }
            System.out.println("Invalid dimension! Must be an integer >= 3.");
        }

        int totalPlayers = size - 1;
        List<Player> players = new ArrayList<>();
        Set<Character> usedSymbols = new HashSet<>();

        for (int i = 1; i <= totalPlayers; i++) {
            System.out.print("Is Player " + i + " a Bot? (y/n): ");
            boolean isBot = scanner.next().equalsIgnoreCase("y");

            System.out.print("Enter Player " + i + " name: ");
            String name = scanner.next();

            char symbol;
            while (true) {
                System.out.print("Enter unique symbol for " + name + " (single char): ");
                symbol = scanner.next().charAt(0);
                if (!usedSymbols.contains(symbol)) {
                    usedSymbols.add(symbol);
                    break;
                }
                System.out.println("Symbol '" + symbol + "' is already taken! Pick another.");
            }

            players.add(new Player(name, symbol, isBot ? PlayerType.BOT : PlayerType.HUMAN));
        }

        BotPlayingStrategy botStrategy = new RandomBotStrategy();
        Game game = new Game(size, players, botStrategy, scanner);
        game.start();
        scanner.close();
    }
}
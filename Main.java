import com.game.gameoflife.model.Cell;
import com.game.gameoflife.model.Universe;
import com.game.gameoflife.service.GameOfLife;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Set<Cell> initialCells = new HashSet<>();

        System.out.println("Enter live cell coordinates (x,y). Empty line to finish:");
        while (true) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) break;
            String[] parts = line.split(",");
            int x = Integer.parseInt(parts[0].trim());
            int y = Integer.parseInt(parts[1].trim());
            initialCells.add(new Cell(x, y));
        }

        Universe universe = new Universe(initialCells);
        GameOfLife game = new GameOfLife();
        Universe next = game.nextGeneration(universe);

        System.out.println("Next generation:");
        next.getLiveCells().forEach(System.out::println);
    }
}

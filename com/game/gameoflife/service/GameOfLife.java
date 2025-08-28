package com.game.gameoflife.service;

import com.game.gameoflife.model.Cell;
import com.game.gameoflife.model.Universe;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class GameOfLife {
    private static final int[][] NEIGHBOURS = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1},          {0, 1},
            {1, -1},  {1, 0}, {1, 1}
    };

    public Universe nextGeneration(Universe universe) {
        Map<Cell, Integer> neighborCount = new HashMap<>();

        // Count neighbours for each live cell
        for (Cell liveCell : universe.getLiveCells()) {
            for (int[] d : NEIGHBOURS) {
                Cell neighbor = liveCell.neighbor(d[0], d[1]);
                neighborCount.merge(neighbor, 1, Integer::sum);
            }
        }

        Set<Cell> newLiveCells = new HashSet<>();

        // Apply rules
        for (Map.Entry<Cell, Integer> entry : neighborCount.entrySet()) {
            Cell cell = entry.getKey();
            int count = entry.getValue();

            if (universe.isAlive(cell) && (count == 2 || count == 3)) {
                newLiveCells.add(cell);
            } else if (!universe.isAlive(cell) && count == 3) {
                newLiveCells.add(cell);
            }
        }

        return new Universe(newLiveCells);
    }
}

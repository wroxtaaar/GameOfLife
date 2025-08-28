package com.game.gameoflife.model;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Universe {
    private final Set<Cell> liveCells;

    public Universe(Set<Cell> liveCells) {
        this.liveCells = new HashSet<>(liveCells);
    }

    public Set<Cell> getLiveCells() {
        return Collections.unmodifiableSet(liveCells);
    }

    public boolean isAlive(Cell cell) {
        return liveCells.contains(cell);
    }
}

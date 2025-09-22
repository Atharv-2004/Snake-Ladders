package com.snakeandladders;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Board {
    private int size;
    private Map<Integer, Cell> cells;
    private List<Entity> entities;

    public Board(int n, List<Entity> entities) {
        this.size = n * n;
        this.entities = entities;
        this.cells = new HashMap<>();

        for (int i = 1; i <= this.size; i++) {
            cells.put(i, new Cell(i));
        }
    }

    public int getSize() {
        return size;
    }

    public Cell getCell(int position) {
        if (position < 1 || position > size) {
            throw new IllegalArgumentException("Position " + position + " is out of bounds (1-" + size + ")");
        }
        return cells.get(position);
    }

    public int applyEntities(int position) {
        int finalPosition = position;

        for (Entity entity : entities) {
            if (entity.getStart() == position) {
                finalPosition = entity.apply(position);
                if (finalPosition != position) {
                    // To be implemented - need GameOutput dependency injection
                    System.out.println("Applied " + entity.getClass().getSimpleName() +
                            " from " + position + " to " + finalPosition);
                }
            }
        }

        return finalPosition;
    }

    public List<Entity> getEntities() {
        return entities;
    }
}

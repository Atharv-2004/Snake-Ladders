package com.snakeandladders;

import java.util.ArrayList;
import java.util.List;

public class EntityGenerator {
    private final EntityCountCalculator countCalculator;
    private final EntityFactory entityFactory;

    public EntityGenerator(EntityCountCalculator countCalculator, EntityFactory entityFactory) {
        this.countCalculator = countCalculator;
        this.entityFactory = entityFactory;
    }

    public List<Entity> generateEntities(int n, Difficulty difficulty) {
        List<Entity> entities = new ArrayList<>();
        int boardSize = n * n;

        int numSnakes = countCalculator.calculateSnakeCount(boardSize, difficulty);
        int numLadders = countCalculator.calculateLadderCount(boardSize, difficulty);

        entities.addAll(entityFactory.createSnakes(boardSize, numSnakes));
        entities.addAll(entityFactory.createLadders(boardSize, numLadders));

        return entities;
    }
}

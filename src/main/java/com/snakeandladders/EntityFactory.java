package com.snakeandladders;

import java.util.List;

public interface EntityFactory {
    List<Entity> createSnakes(int boardSize, int count);
    List<Entity> createLadders(int boardSize, int count);
}

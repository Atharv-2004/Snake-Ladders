package com.snakeandladders;

public interface EntityCountCalculator {
    int calculateSnakeCount(int boardSize, Difficulty difficulty);

    int calculateLadderCount(int boardSize, Difficulty difficulty);
}

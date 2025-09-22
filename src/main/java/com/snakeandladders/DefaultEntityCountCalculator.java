package com.snakeandladders;

public class DefaultEntityCountCalculator implements EntityCountCalculator {
    @Override
    public int calculateSnakeCount(int boardSize, Difficulty difficulty) {
        switch (difficulty) {
            case EASY:
                return boardSize / 20;
            case MEDIUM:
                return boardSize / 15;
            case HARD:
                return boardSize / 10;
            default:
                return boardSize / 15;
        }
    }

    @Override
    public int calculateLadderCount(int boardSize, Difficulty difficulty) {
        switch (difficulty) {
            case EASY:
                return boardSize / 20;
            case MEDIUM:
                return boardSize / 15;
            case HARD:
                return boardSize / 10;
            default:
                return boardSize / 15;
        }
    }
}

package com.snakeandladders;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DefaultEntityFactory implements EntityFactory {
    private static final Random random = new Random();

    @Override
    public List<Entity> createSnakes(int boardSize, int count) {
        List<Entity> snakes = new ArrayList<>();
        List<Integer> usedPositions = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            int head = generateSnakeHead(boardSize, usedPositions);
            int tail = generateSnakeTail(head);

            snakes.add(new Snake(head, tail));
            usedPositions.add(head);
            usedPositions.add(tail);
        }

        return snakes;
    }

    @Override
    public List<Entity> createLadders(int boardSize, int count) {
        List<Entity> ladders = new ArrayList<>();
        List<Integer> usedPositions = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            int start = generateLadderStart(boardSize, usedPositions);
            int end = generateLadderEnd(start, boardSize, usedPositions);

            ladders.add(new Ladder(start, end));
            usedPositions.add(start);
            usedPositions.add(end);
        }

        return ladders;
    }

    private int generateSnakeHead(int boardSize, List<Integer> usedPositions) {
        int head;
        do {
            head = random.nextInt(boardSize / 2) + (boardSize / 2) + 1;
        } while (usedPositions.contains(head));
        return head;
    }

    private int generateSnakeTail(int head) {
        int minTail = Math.max(1, head - 20);
        int maxTail = head - 5;
        return random.nextInt(maxTail - minTail + 1) + minTail;
    }

    private int generateLadderStart(int boardSize, List<Integer> usedPositions) {
        int start;
        do {
            start = random.nextInt(boardSize / 2) + 1;
        } while (usedPositions.contains(start));
        return start;
    }

    private int generateLadderEnd(int start, int boardSize, List<Integer> usedPositions) {
        int end;
        do {
            int minEnd = Math.min(boardSize, start + 10);
            int maxEnd = Math.min(boardSize, start + 25);
            end = random.nextInt(maxEnd - minEnd + 1) + minEnd;
        } while (usedPositions.contains(end) || end <= start);
        return end;
    }
}

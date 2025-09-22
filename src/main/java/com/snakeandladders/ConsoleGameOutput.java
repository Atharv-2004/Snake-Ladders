package com.snakeandladders;

public class ConsoleGameOutput implements GameOutput {
    @Override
    public void printMessage(String message) {
        System.out.println(message);
    }

    @Override
    public void printPlayerRoll(String playerName, int roll) {
        System.out.println(playerName + " rolled: " + roll);
    }

    @Override
    public void printPlayerMove(String playerName, int position) {
        System.out.println(playerName + " moved to " + position);
    }

    @Override
    public void printPlayerMoveWithEntities(String playerName, int position) {
        System.out.println(playerName + " moved to " + position + " (after applying board entities)");
    }

    @Override
    public void printPlayerStart(String playerName) {
        System.out.println(playerName + " has started!");
    }

    @Override
    public void printPlayerNeedsBetterRoll(String playerName) {
        System.out.println(playerName + " needs a better roll to start!");
    }

    @Override
    public void printPlayerRollTooHigh(String playerName, int position) {
        System.out.println(playerName + " rolled too high! Stay at position " + position);
    }

    @Override
    public void printPlayerWin(String playerName) {
        System.out.println(playerName + " wins!");
    }

    @Override
    public void printGameStarted(int playerCount) {
        System.out.println("Game started! " + playerCount + " players ready to play.");
    }

    @Override
    public void printGameFinished() {
        System.out.println("Game is already finished!");
    }

    @Override
    public void printEntityApplied(String entityType, int from, int to) {
        System.out.println("Applied " + entityType + " from " + from + " to " + to);
    }
}

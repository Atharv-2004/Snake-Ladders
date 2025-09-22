package com.snakeandladders;

import java.util.List;

public class Game {
    private Board board;
    private List<Player> players;
    private Dice dice;
    private int currentPlayerIndex;
    private List<Rule> rules;
    private StartingStrategy startingStrategy;
    private GameOutput output;

    public Game(Board board, List<Player> players, Dice dice, StartingStrategy startingStrategy, List<Rule> rules,
            GameOutput output) {
        this.board = board;
        this.players = players;
        this.dice = dice;
        this.startingStrategy = startingStrategy;
        this.rules = rules;
        this.output = output;
        this.currentPlayerIndex = 0;
    }

    public void start() {
        currentPlayerIndex = 0;
        for (Player player : players) {
            player.setPosition(0);
            player.setStarted(false);
        }
        output.printGameStarted(players.size());
    }

    public void takeTurn() {
        if (isFinished()) {
            output.printGameFinished();
            return;
        }

        Player currentPlayer = players.get(currentPlayerIndex);
        int roll = currentPlayer.takeTurn(dice);

        output.printPlayerRoll(currentPlayer.getName(), roll);

        if (!currentPlayer.hasStarted()) {
            if (startingStrategy.canStart(roll)) {
                currentPlayer.setStarted(true);
                currentPlayer.setPosition(1);
                output.printPlayerStart(currentPlayer.getName());
            } else {
                output.printPlayerNeedsBetterRoll(currentPlayer.getName());
                nextPlayer();
                return;
            }
        } else {
            int newPosition = currentPlayer.getPosition() + roll;
            if (newPosition <= board.getSize()) {
                currentPlayer.setPosition(newPosition);

                int finalPosition = board.applyEntities(newPosition);
                if (finalPosition != newPosition) {
                    currentPlayer.setPosition(finalPosition);
                    output.printPlayerMoveWithEntities(currentPlayer.getName(), finalPosition);
                } else {
                    output.printPlayerMove(currentPlayer.getName(), newPosition);
                }
            } else {
                output.printPlayerRollTooHigh(currentPlayer.getName(), currentPlayer.getPosition());
            }
        }

        for (Rule rule : rules) {
            rule.apply(this, currentPlayer, roll);
        }

        if (currentPlayer.getPosition() == board.getSize()) {
            output.printPlayerWin(currentPlayer.getName());
            return;
        }

        nextPlayer();
    }

    public boolean isFinished() {
        return players.stream().anyMatch(player -> player.getPosition() == board.getSize());
    }

    private void nextPlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }

    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }

    public Board getBoard() {
        return board;
    }

    public List<Player> getPlayers() {
        return players;
    }
}

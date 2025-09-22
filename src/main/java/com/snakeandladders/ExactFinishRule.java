package com.snakeandladders;

public class ExactFinishRule implements Rule {

    @Override
    public void apply(Game game, Player player, int roll) {
        // To be implemented
        System.out.println("ExactFinishRule applied for " + player.getName() + " with roll " + roll);
    }

    @Override
    public String toString() {
        return "ExactFinishRule";
    }
}

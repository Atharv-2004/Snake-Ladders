package com.snakeandladders;

public class ExtraTurnRule implements Rule {

    @Override
    public void apply(Game game, Player player, int roll) {
        // To be implemented
        System.out.println("ExtraTurnRule applied for " + player.getName() + " with roll " + roll);
    }

    @Override
    public String toString() {
        return "ExtraTurnRule";
    }
}

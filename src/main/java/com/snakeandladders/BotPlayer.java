package com.snakeandladders;

public class BotPlayer extends Player {

    public BotPlayer(String name) {
        super(name, true);
    }

    @Override
    public int takeTurn(Dice dice) {
        try {
            Thread.sleep(1000); // 1 second delay
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        int roll = dice.roll();
        System.out.println(getName() + " (Bot) rolled: " + roll);
        
        return roll;
    }
}

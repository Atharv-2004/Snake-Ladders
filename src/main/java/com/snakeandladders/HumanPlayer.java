package com.snakeandladders;

import java.util.Scanner;

public class HumanPlayer extends Player {
    private Scanner scanner;

    public HumanPlayer(String name) {
        super(name, false);
        this.scanner = new Scanner(System.in);
    }

    @Override
    public int takeTurn(Dice dice) {
        System.out.println(getName() + ", press Enter to roll the dice...");
        scanner.nextLine();
        
        int roll = dice.roll();
        System.out.println(getName() + " rolled: " + roll);
        
        return roll;
    }

    public void close() {
        if (scanner != null) {
            scanner.close();
        }
    }
}

package com.snakeandladders;

public class StartOnAnyRoll implements StartingStrategy {
    
    @Override
    public boolean canStart(int roll) {
        return true;
    }

    @Override
    public String toString() {
        return "StartOnAnyRoll";
    }
}

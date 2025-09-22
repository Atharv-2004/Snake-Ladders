package com.snakeandladders;

public interface Rule {
    
    void apply(Game game, Player player, int roll);
}

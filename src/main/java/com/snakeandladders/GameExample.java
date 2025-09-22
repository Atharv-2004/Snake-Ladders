package com.snakeandladders;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GameExample {
    
    public static void main(String[] args) {
        int boardSize = 6;
        
        EntityCountCalculator countCalculator = new DefaultEntityCountCalculator();
        EntityFactory entityFactory = new DefaultEntityFactory();
        EntityGenerator generator = new EntityGenerator(countCalculator, entityFactory);
        List<Entity> entities = generator.generateEntities(boardSize, Difficulty.MEDIUM);
        
        Board board = new Board(boardSize, entities);
        
        List<Player> players = new ArrayList<>();
        players.add(new HumanPlayer("Alice"));
        players.add(new BotPlayer("Bot Bob"));
        
        Dice dice = new Dice(6);
        
        StartingStrategy startingStrategy = new StartOnSix();
        
        List<Rule> rules = Arrays.asList(
            new ExtraTurnRule(),
            new ExactFinishRule()
        );
        
        GameOutput output = new ConsoleGameOutput();
        Game game = new Game(board, players, dice, startingStrategy, rules, output);
        game.start();
        
        System.out.println("\n=== Playing a few turns ===");
        for (int i = 0; i < 10 && !game.isFinished(); i++) {
            System.out.println("\n--- Turn " + (i + 1) + " ---");
            game.takeTurn();
        }
        
        if (game.isFinished()) {
            System.out.println("\n🎉 Game finished! 🎉");
        } else {
            System.out.println("\nGame continues... (stopped after 10 turns for demo)");
        }
    }
}

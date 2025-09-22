# Snake and Ladders Game

A Java implementation of the classic Snake and Ladders game following SOLID principles and clean OOP design.

## Project Structure

```
src/main/java/com/snakeandladders/
├── Game.java                      # Main game orchestrator
├── Board.java                     # Game board with cells and entities
├── Cell.java                      # Individual board cell
├── Dice.java                      # Dice for rolling
├── Player.java                    # Abstract player class
├── HumanPlayer.java               # Human player implementation
├── BotPlayer.java                 # Bot player implementation
├── Entity.java                    # Interface for board entities
├── Snake.java                     # Snake entity implementation
├── Ladder.java                    # Ladder entity implementation
├── Difficulty.java                # Enum for game difficulty levels
├── EntityGenerator.java           # Coordinator for generating entities
├── EntityCountCalculator.java     # Interface for calculating entity counts
├── DefaultEntityCountCalculator.java # Default count calculation strategy
├── EntityFactory.java             # Interface for creating entities
├── DefaultEntityFactory.java      # Default entity creation strategy
├── GameOutput.java                # Interface for game output
├── ConsoleGameOutput.java         # Console output implementation
├── StartingStrategy.java          # Interface for starting strategies
├── StartOnAnyRoll.java            # Strategy: start on any roll
├── StartOnSix.java                # Strategy: start only on 6
├── Rule.java                      # Interface for game rules
├── ExtraTurnRule.java             # Rule for extra turns
├── ExactFinishRule.java           # Rule for exact finish requirement
└── GameExample.java               # Example usage demonstration
```

## UML Diagram

![UML Diagram]("D:\Projects\Snake&Ladders\src\main\java\com\snakeandladders\uml snake and ladder.png")


```plantuml
@startuml
title Snake and Ladders Game (Java) - SOLID Refined Design

class Game {
  - Board board
  - List<Player> players
  - Dice dice
  - int currentPlayerIndex
  - List<Rule> rules
  - StartingStrategy startingStrategy
  - GameOutput output
  + Game(Board board, List<Player> players, Dice dice, StartingStrategy startingStrategy, List<Rule> rules, GameOutput output)
  + void start()
  + void takeTurn()
  + boolean isFinished()
  + Player getCurrentPlayer()
  + Board getBoard()
  + List<Player> getPlayers()
}

enum Difficulty {
  EASY
  MEDIUM
  HARD
}

class Board {
  - int size
  - Map<Integer, Cell> cells
  - List<Entity> entities
  + Board(int n, List<Entity> entities)
  + int getSize()
  + Cell getCell(int position)
  + int applyEntities(int position)
  + List<Entity> getEntities()
}

class EntityGenerator {
  - EntityCountCalculator countCalculator
  - EntityFactory entityFactory
  + EntityGenerator(EntityCountCalculator countCalculator, EntityFactory entityFactory)
  + List<Entity> generateEntities(int n, Difficulty difficulty)
}

interface EntityCountCalculator {
  + int calculateSnakeCount(int boardSize, Difficulty difficulty)
  + int calculateLadderCount(int boardSize, Difficulty difficulty)
}

class DefaultEntityCountCalculator implements EntityCountCalculator {
  + int calculateSnakeCount(int boardSize, Difficulty difficulty)
  + int calculateLadderCount(int boardSize, Difficulty difficulty)
}

interface EntityFactory {
  + List<Entity> createSnakes(int boardSize, int count)
  + List<Entity> createLadders(int boardSize, int count)
}

class DefaultEntityFactory implements EntityFactory {
  - Random random
  + List<Entity> createSnakes(int boardSize, int count)
  + List<Entity> createLadders(int boardSize, int count)
  - int generateSnakeHead(int boardSize, List<Integer> usedPositions)
  - int generateSnakeTail(int head)
  - int generateLadderStart(int boardSize, List<Integer> usedPositions)
  - int generateLadderEnd(int start, int boardSize, List<Integer> usedPositions)
}

interface GameOutput {
  + void printMessage(String message)
  + void printPlayerRoll(String playerName, int roll)
  + void printPlayerMove(String playerName, int position)
  + void printPlayerMoveWithEntities(String playerName, int position)
  + void printPlayerStart(String playerName)
  + void printPlayerNeedsBetterRoll(String playerName)
  + void printPlayerRollTooHigh(String playerName, int position)
  + void printPlayerWin(String playerName)
  + void printGameStarted(int playerCount)
  + void printGameFinished()
  + void printEntityApplied(String entityType, int from, int to)
}

class ConsoleGameOutput implements GameOutput {
  + void printMessage(String message)
  + void printPlayerRoll(String playerName, int roll)
  + void printPlayerMove(String playerName, int position)
  + void printPlayerMoveWithEntities(String playerName, int position)
  + void printPlayerStart(String playerName)
  + void printPlayerNeedsBetterRoll(String playerName)
  + void printPlayerRollTooHigh(String playerName, int position)
  + void printPlayerWin(String playerName)
  + void printGameStarted(int playerCount)
  + void printGameFinished()
  + void printEntityApplied(String entityType, int from, int to)
}

class Cell {
  - int position
  + Cell(int position)
  + int getPosition()
  + String toString()
  + boolean equals(Object obj)
  + int hashCode()
}

class Dice {
  - int sides
  - Random random
  + Dice(int sides)
  + int roll()
  + int getSides()
  + String toString()
}

abstract class Player {
  - String name
  - int position
  - boolean isBot
  - boolean hasStarted
  + Player(String name, boolean isBot)
  + String getName()
  + int getPosition()
  + void setPosition(int pos)
  + boolean isBot()
  + boolean hasStarted()
  + void setStarted(boolean started)
  + abstract int takeTurn(Dice dice)
  + String toString()
  + boolean equals(Object obj)
  + int hashCode()
}

class HumanPlayer extends Player {
  - Scanner scanner
  + HumanPlayer(String name)
  + int takeTurn(Dice dice)
  + void close()
}

class BotPlayer extends Player {
  + BotPlayer(String name)
  + int takeTurn(Dice dice)
}

interface Entity {
  + int getStart()
  + int getEnd()
  + int apply(int position)
}

class Snake implements Entity {
  - int head
  - int tail
  + Snake(int head, int tail)
  + int getStart()
  + int getEnd()
  + int apply(int position)
  + String toString()
  + boolean equals(Object obj)
  + int hashCode()
}

class Ladder implements Entity {
  - int start
  - int end
  + Ladder(int start, int end)
  + int getStart()
  + int getEnd()
  + int apply(int position)
  + String toString()
  + boolean equals(Object obj)
  + int hashCode()
}

interface StartingStrategy {
  + boolean canStart(int roll)
}

class StartOnAnyRoll implements StartingStrategy {
  + boolean canStart(int roll)
  + String toString()
}

class StartOnSix implements StartingStrategy {
  + boolean canStart(int roll)
  + String toString()
}

interface Rule {
  + void apply(Game game, Player player, int roll)
}

class ExtraTurnRule implements Rule {
  + void apply(Game game, Player player, int roll)
  + String toString()
}

class ExactFinishRule implements Rule {
  + void apply(Game game, Player player, int roll)
  + String toString()
}

class GameExample {
  + static void main(String[] args)
}

' Relationships
Game --> Board
Game --> Player
Game --> Dice
Game --> StartingStrategy
Game --> Rule
Game --> GameOutput
Board "1" --> "*" Entity
Board "1" --> "*" Cell
EntityGenerator --> EntityCountCalculator
EntityGenerator --> EntityFactory
EntityCountCalculator <|.. DefaultEntityCountCalculator
EntityFactory <|.. DefaultEntityFactory
GameOutput <|.. ConsoleGameOutput
Player <|-- HumanPlayer
Player <|-- BotPlayer
Entity <|-- Snake
Entity <|-- Ladder
StartingStrategy <|.. StartOnAnyRoll
StartingStrategy <|.. StartOnSix
Rule <|.. ExtraTurnRule
Rule <|.. ExactFinishRule
GameExample ..> Game
GameExample ..> EntityGenerator
GameExample ..> Board
GameExample ..> Player
GameExample ..> Dice
GameExample ..> StartingStrategy
GameExample ..> Rule
GameExample ..> GameOutput
@enduml
```

## Design Principles

### SOLID Principles Applied

1. **Single Responsibility Principle (SRP)**

   - Each class has a single, well-defined responsibility
   - `Game` orchestrates gameplay, `Board` manages the game board, `Player` handles player state
   - `EntityGenerator` coordinates entity creation, `EntityCountCalculator` calculates counts, `EntityFactory` creates entities
   - `GameOutput` handles all output operations, `ConsoleGameOutput` provides console implementation

2. **Open/Closed Principle (OCP)**

   - The system is open for extension through interfaces (`Entity`, `StartingStrategy`, `Rule`, `GameOutput`, `EntityCountCalculator`, `EntityFactory`)
   - New entity types, starting strategies, rules, output formats, and entity generation strategies can be added without modifying existing code

3. **Liskov Substitution Principle (LSP)**

   - `HumanPlayer` and `BotPlayer` can be used interchangeably wherever `Player` is expected
   - All `Entity` implementations can be used interchangeably
   - All `GameOutput` implementations can be used interchangeably
   - All `EntityCountCalculator` and `EntityFactory` implementations can be used interchangeably

4. **Interface Segregation Principle (ISP)**

   - Interfaces are focused and specific (`Entity`, `StartingStrategy`, `Rule`, `GameOutput`, `EntityCountCalculator`, `EntityFactory`)
   - Clients only depend on methods they actually use

5. **Dependency Inversion Principle (DIP)**
   - High-level modules depend on abstractions (`StartingStrategy`, `Rule`, `GameOutput`, `EntityCountCalculator`, `EntityFactory` interfaces)
   - Concrete implementations are injected through constructors
   - No direct dependencies on concrete classes in high-level modules

### Design Patterns Used

1. **Strategy Pattern**

   - **Implementation**: `StartingStrategy`, `EntityCountCalculator`, `EntityFactory` interfaces with multiple implementations
   - **Reason**: Allows runtime selection of algorithms without changing the client code. Different starting rules, entity counting strategies, and entity creation methods can be swapped without modifying the core game logic.
   - **Benefits**: Open/Closed Principle compliance, easy addition of new strategies, reduced conditional logic

2. **Template Method Pattern**

   - **Implementation**: `Player` abstract class with `takeTurn()` as the template method
   - **Reason**: Defines the common structure for player turns while allowing subclasses to implement specific behaviors (human vs bot interaction). Ensures consistent turn flow while enabling customization.
   - **Benefits**: Code reuse, consistent behavior, easy extension for new player types

3. **Factory Pattern**

   - **Implementation**: `EntityGenerator` coordinates creation using `EntityFactory` and `EntityCountCalculator`
   - **Reason**: Centralizes complex entity creation logic and separates the creation process from the business logic. Makes it easy to change how entities are created without affecting the game.
   - **Benefits**: Single responsibility, easy testing, flexible entity generation strategies

4. **Command Pattern**

   - **Implementation**: `Rule` interface with `ExtraTurnRule` and `ExactFinishRule` implementations
   - **Reason**: Encapsulates game rules as objects, allowing them to be applied, queued, and potentially undone. Makes the rule system extensible and testable.
   - **Benefits**: Decouples rule execution from game logic, enables rule composition, supports undo/redo functionality

5. **Dependency Injection Pattern**

   - **Implementation**: Constructor injection in `Game`, `EntityGenerator`, and other classes
   - **Reason**: Promotes loose coupling by making classes depend on abstractions rather than concrete implementations. Enables easy testing and configuration changes.
   - **Benefits**: Testability, flexibility, reduced coupling, easier maintenance

6. **Observer Pattern (Implicit)**

   - **Implementation**: `GameOutput` interface with `ConsoleGameOutput` implementation
   - **Reason**: Decouples game logic from output formatting. Game state changes are communicated through the output interface without the game knowing about specific output implementations.
   - **Benefits**: Flexible output formats, easy addition of logging, separation of concerns

7. **Builder Pattern (Implicit)**

   - **Implementation**: `GameExample` demonstrates step-by-step game construction
   - **Reason**: Simplifies complex object creation by breaking it into manageable steps. Makes the game setup process clear and maintainable.
   - **Benefits**: Readable code, flexible construction, easy to modify setup process

8. **Interface Segregation Pattern**

   - **Implementation**: Small, focused interfaces like `Entity`, `StartingStrategy`, `Rule`
   - **Reason**: Clients only depend on methods they actually use. Prevents unnecessary dependencies and makes the system more maintainable.
   - **Benefits**: Reduced coupling, easier testing, cleaner interfaces

9. **Single Responsibility Pattern**
   - **Implementation**: Each class has one clear purpose (e.g., `GameOutput` only handles output, `EntityCountCalculator` only calculates counts)
   - **Reason**: Makes classes easier to understand, test, and maintain. Reduces the impact of changes.
   - **Benefits**: Better maintainability, easier testing, clearer code structure

## Features

- **Flexible Board Generation**: Entities are generated based on difficulty level using configurable strategies
- **Multiple Player Types**: Support for both human and bot players with different interaction patterns
- **Configurable Rules**: Extensible rule system for different game variations
- **Strategy Pattern**: Different starting strategies can be easily swapped at runtime
- **Clean Architecture**: Well-separated concerns and clear interfaces following SOLID principles
- **Dependency Injection**: All dependencies are injected, making the system highly testable
- **Multiple Output Formats**: Support for different output mechanisms (console, file, GUI, etc.)
- **Extensible Entity System**: Easy addition of new board entities and generation strategies

## Architectural Benefits

### **Testability**

- All dependencies can be easily mocked for unit testing
- Each class can be tested in isolation
- Clear separation of concerns makes testing straightforward

### **Maintainability**

- Single responsibility principle ensures changes are localized
- Interface-based design makes refactoring safer
- Clear naming and structure make code self-documenting

### **Extensibility**

- New strategies can be added without modifying existing code
- New output formats can be implemented by creating new `GameOutput` implementations
- New entity types can be added by implementing the `Entity` interface
- New rules can be added by implementing the `Rule` interface

### **Flexibility**

- Game behavior can be configured at runtime through dependency injection
- Different difficulty levels can have different entity generation strategies
- Output can be redirected to different targets without code changes

## Usage

This implementation provides the structure and interfaces for a Snake and Ladders game. The actual game logic and rules are implemented as stubs that can be extended based on specific requirements.

## Building and Running

```bash
# Compile the project
javac -d bin src/main/java/com/snakeandladders/*.java

# Run the game (you'll need to create a main method)
java -cp bin com.snakeandladders.Game
```

## Extensibility

The design allows for easy extension:

- **New Entity Types**: Implement the `Entity` interface
- **New Starting Strategies**: Implement the `StartingStrategy` interface
- **New Game Rules**: Implement the `Rule` interface
- **New Player Types**: Extend the `Player` abstract class

This modular design ensures the game can be easily customized and extended without modifying existing code.

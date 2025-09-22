package com.snakeandladders;

public abstract class Player {
    private String name;
    private int position;
    private boolean isBot;
    private boolean hasStarted;

    public Player(String name, boolean isBot) {
        this.name = name;
        this.isBot = isBot;
        this.position = 0;
        this.hasStarted = false;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int pos) {
        this.position = pos;
    }

    public boolean isBot() {
        return isBot;
    }

    public boolean hasStarted() {
        return hasStarted;
    }

    public void setStarted(boolean started) {
        this.hasStarted = started;
    }

    public abstract int takeTurn(Dice dice);

    @Override
    public String toString() {
        return "Player{" +
                "name='" + name + '\'' +
                ", position=" + position +
                ", isBot=" + isBot +
                ", hasStarted=" + hasStarted +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Player player = (Player) obj;
        return name.equals(player.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}

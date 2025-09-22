package com.snakeandladders;

public class Snake implements Entity {
    private int head;
    private int tail;

    public Snake(int head, int tail) {
        if (head <= tail) {
            throw new IllegalArgumentException("Snake head must be higher than tail");
        }
        this.head = head;
        this.tail = tail;
    }

    @Override
    public int getStart() {
        return head;
    }

    @Override
    public int getEnd() {
        return tail;
    }

    @Override
    public int apply(int position) {
        if (position == head) {
            return tail;
        }
        return position;
    }

    @Override
    public String toString() {
        return "Snake{" +
                "head=" + head +
                ", tail=" + tail +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Snake snake = (Snake) obj;
        return head == snake.head && tail == snake.tail;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(head) + Integer.hashCode(tail);
    }
}

package com.snakeandladders;

public class Ladder implements Entity {
    private int start;
    private int end;

    public Ladder(int start, int end) {
        if (start >= end) {
            throw new IllegalArgumentException("Ladder start must be lower than end");
        }
        this.start = start;
        this.end = end;
    }

    @Override
    public int getStart() {
        return start;
    }

    @Override
    public int getEnd() {
        return end;
    }

    @Override
    public int apply(int position) {
        if (position == start) {
            return end;
        }
        return position;
    }

    @Override
    public String toString() {
        return "Ladder{" +
                "start=" + start +
                ", end=" + end +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Ladder ladder = (Ladder) obj;
        return start == ladder.start && end == ladder.end;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(start) + Integer.hashCode(end);
    }
}

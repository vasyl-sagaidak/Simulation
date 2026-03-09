package org.example.entity.global;

public final class Position {
    private final int x;
    private final int y;

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Очень часто в таких проектах в Position добавляют:
//    public Position move(int dx, int dy) {
//        return new Position(x + dx, y + dy);
//    }

//   или

//    public List<Position> getNeighbors() {
//        return new ArrayList<>();
//    }

    // Position начинает становиться удобным value-object для pathfinding.

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o == null) {
            return false;
        }
        if (o.getClass().equals(Position.class)) {
            Position current = (Position) o;
            return this.x == current.x && this.y == current.y;
        }
        return false;
    }

    @Override
    public int hashCode() {
        int hash = 17;
        hash = 31 * hash + x;
        hash = 31 * hash + y;
        return hash;
    }

    @Override
    public String toString() {
        return "Position{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }
}

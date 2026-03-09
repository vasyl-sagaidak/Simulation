package org.example.entity.global;

import org.example.entity.Pathfinder;

import java.util.List;

public abstract class Creature extends Entity {
    private final int speed; // cколько клеток ходит существо за один ход
    private int health;

    public Creature(Position position, int speed, int health) {
        super(position);
        this.speed = speed;
        this.health = health;
    }

    public final void move(WorldMap worldMap) {

        Pathfinder pathfinder = worldMap.getPathfinder();

        for (Position neighbor : pathfinder.getNeighbors(getPosition())) {
            Entity entity = worldMap.getEntity(neighbor);

            if (entity != null && getTargetType().isInstance(entity)) {
                interact(entity, worldMap);
                return;
            }
        }

        List<Position> path = pathfinder.findPathToNearest(
                worldMap,
                getPosition(),
                getTargetType()
        );

        if (path.isEmpty()) {
            return;
        }

        int steps = Math.min(speed, path.size());

        if (steps == 0) {
            return;
        }

        Position targetPosition = path.get(steps - 1);

        Entity entity = worldMap.getEntity(targetPosition);

        if (entity != null && getTargetType().isInstance(entity)) {
            interact(entity,worldMap);
            return;
        }
        worldMap.moveEntity(this, targetPosition);
    }

    protected abstract Class<? extends Entity> getTargetType();

    protected abstract void interact(Entity target, WorldMap worldMap);

    public int getSpeed() {
        return speed;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void takeDamage(int damage) {
        health -= damage;
    }

    protected boolean isAdjacent(Position p1, Position p2) {
        int dx = Math.abs(p1.getX() - p2.getX());
        int dy = Math.abs(p1.getY() - p2.getY());
     return dx + dy == 1;
    }

}

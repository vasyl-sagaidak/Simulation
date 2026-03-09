package org.example.entity;

import org.example.entity.global.Creature;
import org.example.entity.global.Entity;
import org.example.entity.global.Position;
import org.example.entity.global.WorldMap;

public class Predator extends Creature {
    private int attackPower;

    public Predator(Position position, int speed, int health, int attackPower) {
        super(position, speed, health);
        this.attackPower = attackPower;
    }

    @Override
    protected Class<? extends Entity> getTargetType() {
        return Herbivore.class;
    }

    @Override
    protected void interact(Entity target, WorldMap worldMap) {
        Herbivore herbivore = (Herbivore) target;

        herbivore.takeDamage(attackPower);

        if (!herbivore.isAlive()) {
            worldMap.removeEntity(herbivore);
        }
    }
}

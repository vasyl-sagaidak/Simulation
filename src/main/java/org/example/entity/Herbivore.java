package org.example.entity;

import org.example.entity.global.Creature;
import org.example.entity.global.Entity;
import org.example.entity.global.Position;
import org.example.entity.global.WorldMap;

import java.security.SecureRandom;

import static org.example.entity.Constants.HERBIVORE_EAT_POWER;

public class Herbivore extends Creature {
    private int biteSize;

    public Herbivore(Position position, int speed, int health) {
        super(position, speed, health);
        this.biteSize= new SecureRandom().nextInt(80) + HERBIVORE_EAT_POWER;

    }

    @Override
    protected Class<? extends Entity> getTargetType() {
        return Grass.class;
    }

    @Override
    protected void interact(Entity target, WorldMap worldMap) {
        Grass grass = (Grass) target;

        grass.decreaseAmount(biteSize);

        if (grass.isConsumed()) {
            worldMap.removeEntity(grass);
        }
    }
}

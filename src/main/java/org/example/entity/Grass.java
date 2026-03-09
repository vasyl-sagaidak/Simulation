package org.example.entity;

import org.example.entity.global.Entity;
import org.example.entity.global.Position;

public class Grass extends Entity {
    private int amount;

    public Grass (Position position, int amount) {
        super(position);
        this.amount = amount;
    }

    public void increaseAmount(int amount) {
        this.amount = Math.min(this.amount + amount, Constants.MAX_GRASS_LEVEL);
    }

    public void decreaseAmount(int amount) {
        this.amount -= amount;
    }

    public boolean isConsumed() {
        return amount <= 0;
    }
}

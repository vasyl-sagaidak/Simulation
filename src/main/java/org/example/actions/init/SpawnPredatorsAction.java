package org.example.actions.init;

import static org.example.entity.Constants.*;

import org.example.actions.Actions;
import org.example.entity.AttackRates;
import org.example.entity.Predator;
import org.example.entity.global.Position;
import org.example.entity.global.WorldMap;

import java.security.SecureRandom;

public class SpawnPredatorsAction implements Actions {
    private final int total;
    private final SecureRandom random;

    public SpawnPredatorsAction(int count, final SecureRandom random) {
        this.total = count;
        this.random = random;
    }

    @Override
    public void execute(WorldMap worldMap) {

        for (int i = 0; i < total; i++) {

            Position availableFreePosition
                    = worldMap.getRandomFreePosition(random);

            int speed = random.nextInt(PREDATORS_SPEED_BOUND) + 1;
            int attack = getRandomAttackLevel();

            Predator newPredator = new Predator(
                    availableFreePosition,
                    speed,
                    CREATURES_MAX_HEALTH,
                    attack
            );

            worldMap.addEntity(newPredator);
        }
    }

    private int getRandomAttackLevel(){
        AttackRates[] rates = AttackRates.values();
        return rates[random.nextInt(AttackRates.values().length)]
                .getAttackRate();
    }
}
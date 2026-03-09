package org.example.actions.init;

import static org.example.entity.Constants.*;

import org.example.actions.Actions;
import org.example.entity.Herbivore;
import org.example.entity.global.Position;
import org.example.entity.global.WorldMap;

import java.security.SecureRandom;

public class SpawnHerbivoresAction implements Actions {
    private final int total;
    private final SecureRandom random;

    public SpawnHerbivoresAction(int count, final SecureRandom random) {
        this.total = count;
        this.random = random;
    }

    @Override
    public void execute(WorldMap worldMap) {

        for (int i = 0; i < total; i++) {

            Position availableFreePosition =
                    worldMap.getRandomFreePosition(random);

            int herbivoreSpeed = random.nextInt(HERBIVORES_SPEED_BOUND) + 1;

            Herbivore newHerbivore = new Herbivore(
                    availableFreePosition,
                    herbivoreSpeed,
                    CREATURES_MAX_HEALTH
            );

            worldMap.addEntity(newHerbivore);
        }
    }
}

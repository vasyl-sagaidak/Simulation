package org.example.actions.turn;

import static org.example.entity.Constants.*;

import org.example.actions.Actions;
import org.example.entity.Herbivore;
import org.example.entity.global.Position;
import org.example.entity.global.WorldMap;

import java.security.SecureRandom;

public class RespawnHerbivoresAction implements Actions {
    private final int minPopulation;
    private final int spawnCount;
    private final SecureRandom random;

    public RespawnHerbivoresAction(int minPopulation, int spawnCount, final SecureRandom random) {
        this.minPopulation = minPopulation;
        this.spawnCount = spawnCount;
        this.random = random;
    }

    @Override
    public void execute(WorldMap worldMap) {
        long herbivores = worldMap.getAllCreatures().stream()
                .filter(c -> c instanceof Herbivore)
                .count();
        if (herbivores >= minPopulation) {
            return;
        }
        for (int i = 0; i < spawnCount; i++) {
            Position availableFreePosition = worldMap.getRandomFreePosition(random);
            if (availableFreePosition == null) {
                break;
            }
            worldMap.addEntity(new Herbivore(availableFreePosition,
                    random.nextInt(HERBIVORES_SPEED_BOUND), CREATURES_MAX_HEALTH));

        }
    }
}

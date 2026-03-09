package org.example.actions.init;

import org.example.actions.Actions;
import org.example.entity.Grass;
import org.example.entity.global.Position;
import org.example.entity.global.WorldMap;

import java.security.SecureRandom;

import static org.example.entity.Constants.*;

public class SpawnGrassAction implements Actions {
    private final int maxGrass;
    private final SecureRandom random;

    public SpawnGrassAction(int maxGrass, final SecureRandom random) {
        this.maxGrass = maxGrass;
        this.random = random;
    }

    @Override
    public void execute(WorldMap worldMap) {
        int currentGrass = (int) worldMap.getAllEntities().stream()
                .filter(e -> e instanceof Grass)
                .count();

        if (currentGrass >= maxGrass) {
            return;
        }

        int grassToSpawn = maxGrass - currentGrass;


        for (int i = 0; i < grassToSpawn; i++) {

            int randomInitGrassLevel = random.nextInt(INIT_GRASS_BOUND) + 10;

            Position availableFreePosition = worldMap.getRandomFreePosition(random);
            worldMap.addEntity(new Grass(availableFreePosition, randomInitGrassLevel));

        }
    }
}

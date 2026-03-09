package org.example.actions.init;

import org.example.actions.Actions;
import org.example.entity.Tree;
import org.example.entity.global.Position;
import org.example.entity.global.WorldMap;

import java.security.SecureRandom;

public class SpawnTreesAction implements Actions {
    private final int total;
    private final SecureRandom random;

    public SpawnTreesAction(int treesCount, final SecureRandom random) {
        this.total = treesCount;
        this.random = random;
    }

    @Override
    public void execute(WorldMap worldMap) {
        for (int i = 0; i < total; i++) {
            Position availableFreePosition
                    = worldMap.getRandomFreePosition(random);
            worldMap.addEntity(new Tree(availableFreePosition));
        }
    }
}

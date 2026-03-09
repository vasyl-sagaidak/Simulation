package org.example.actions.init;

import org.example.actions.Actions;
import org.example.entity.Rock;
import org.example.entity.global.Position;
import org.example.entity.global.WorldMap;

import java.security.SecureRandom;

public class SpawnRocksAction implements Actions {
 private final int total;
 private final SecureRandom random;

 public SpawnRocksAction(int rocksCount, final SecureRandom random) {
     this.total = rocksCount;
     this.random = random;
 }

    @Override
    public void execute(WorldMap worldMap) {
        for (int i = 0; i < total; i++) {
            Position availableFreePosition
                    = worldMap.getRandomFreePosition(random);
            worldMap.addEntity(new Rock(availableFreePosition));
        }
    }
}

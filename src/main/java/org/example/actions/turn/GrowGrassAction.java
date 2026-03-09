package org.example.actions.turn;

import org.example.actions.Actions;
import org.example.entity.Grass;
import org.example.entity.global.WorldMap;

import static org.example.entity.Constants.GROW_PER_TICK;

public class GrowGrassAction implements Actions {

    @Override
    public void execute(WorldMap worldMap) {

        for (Grass grass : worldMap.getAllGrass()) {
                grass.increaseAmount(GROW_PER_TICK);
        }
    }
}

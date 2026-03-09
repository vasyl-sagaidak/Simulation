package org.example.actions.turn;

import org.example.actions.Actions;
import org.example.entity.global.Creature;
import org.example.entity.global.WorldMap;

import java.util.ArrayList;
import java.util.List;

public class AllCreaturesTurnAction implements Actions {

    @Override
    public void execute(WorldMap worldMap) {

        final List<Creature> creaturesCopy
                = new ArrayList<>(worldMap.getAllCreatures());

        for (Creature creature : creaturesCopy) {
            if (!worldMap.isAlive(creature)) {
                continue;
            }
            creature.move(worldMap);
        }
    }
}

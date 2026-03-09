package org.example;

import org.example.actions.init.SpawnGrassAction;
import org.example.actions.init.SpawnHerbivoresAction;
import org.example.actions.init.SpawnPredatorsAction;
import org.example.actions.init.SpawnRocksAction;
import org.example.actions.init.SpawnTreesAction;
import org.example.actions.turn.AllCreaturesTurnAction;
import org.example.actions.turn.GrowGrassAction;
import org.example.actions.turn.RespawnHerbivoresAction;
import org.example.entity.global.WorldMap;
import org.example.visual.VisualRenderer;

import java.security.SecureRandom;

import static org.example.Settings.*;

public class Simulation {
    private final SecureRandom random = new SecureRandom();
    private final WorldMap map = new WorldMap(SET_MAP_SIDE_SIZE,SET_MAP_SIDE_SIZE);
    private final VisualRenderer renderer = new VisualRenderer();

    private SpawnTreesAction spawnTreesAction = new SpawnTreesAction(SET_TREES_QUANTITY, random);
    private SpawnRocksAction spawnRocksAction = new SpawnRocksAction(SET_ROCKS_QUANTITY, random);
    private SpawnGrassAction spawnGrassAction = new SpawnGrassAction(INIT_GRASS_QUANTITY, random);
    private SpawnPredatorsAction spawnPredatorsAction = new SpawnPredatorsAction(INIT_PREDATORS_QUANTITY, random);
    private SpawnHerbivoresAction spawnHerbivoresAction = new SpawnHerbivoresAction(INIT_HERBIVORES_QUANTITY , random);

    private final AllCreaturesTurnAction allCreaturesTurnAction = new AllCreaturesTurnAction();
    private final RespawnHerbivoresAction respawnHerbivoresAction = new RespawnHerbivoresAction(MIN_GRASS, ADD_GRASS, random);
    private final GrowGrassAction growGrassAction = new GrowGrassAction();

    private boolean started = true;
    private boolean spinning = true;
    private int movesCounter;

    public void nextTurn() {

        allCreaturesTurnAction.execute(map);

        movesCounter++;

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void startSimulation() {

            if (TREES_TRIGGER == 1) spawnTreesAction.execute(map);
            if (ROCKS_TRIGGER == 1) spawnRocksAction.execute(map);
            if (GRASS_TRIGGER == 1) spawnGrassAction.execute(map);
            if (HERBIVORES_TRIGGER == 1) spawnHerbivoresAction.execute(map);
            if (PREDATORS_TRIGGER == 1) spawnPredatorsAction.execute(map);

            while (started) {
                while(spinning) {
                    nextTurn();
                    respawnHerbivoresAction.execute(map);
                    growGrassAction.execute(map);

                    renderer.render(map);
                    System.out.println("Turn: " + movesCounter);
                }
            }
    }

    public void pauseSimulation() {
        spinning = false;
    }

    public void stopSimulation() {
        started = false;
    }

    public void resumeSimulation() {
        spinning = true;
    }

}

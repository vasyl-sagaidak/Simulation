package org.example.entity.global;

import static org.junit.jupiter.api.Assertions.*;

import org.example.entity.Herbivore;
import org.example.entity.Predator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

class WorldMapTest {
    Map<Position, Entity> entities;
    Creature herbivore;
    Creature predator;

    @BeforeEach
    public void prepareData() {
        entities = new HashMap<>();
        herbivore = new Herbivore(new Position(1,1), 3, 100);
        predator = new Predator(new Position(5,7), 1, 100, 10);
    }

    @Test
    void testIsCellEmpty() {
        assertTrue(entities.isEmpty());
        entities.put(herbivore.getPosition(), herbivore);
        assertFalse(entities.isEmpty());
    }

    @Test
    void testAddEntity() {
        assertTrue(entities.isEmpty());
        entities.put(herbivore.getPosition(), herbivore);

    }

    @Test
    void removeEntity() {
        entities.put(predator.getPosition(), predator);
        assertFalse(entities.isEmpty());
        entities.remove(predator.getPosition());
        assertTrue(entities.isEmpty());
    }

    @Test
    void moveEntity() {
    }

    @Test
    void getEntity() {
    entities.put(herbivore.getPosition(), herbivore);
        assertEquals(herbivore, entities.get(new Position(1,1)));
    }

    @Test
    void getAllEntities() {
    }

    @Test
    void getAllCreatures() {
    }
}
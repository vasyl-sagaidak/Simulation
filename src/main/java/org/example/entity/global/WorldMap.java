package org.example.entity.global;

import org.example.entity.Grass;
import org.example.entity.Herbivore;
import org.example.entity.Pathfinder;
import org.example.entity.Predator;

import java.security.SecureRandom;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class WorldMap {
    private final Map<Position, Entity> entities;
    private final Set<Position> freeCells;
    private final Pathfinder pathfinder;
    private final int width;
    private final int height;
    private final Set<Creature> creatureSet = new HashSet<>();
    private final Set<Grass> grassSet = new HashSet<>();
    private final Set<Predator> predatorSet = new HashSet<>();
    private final Set<Herbivore> herbivoreSet = new HashSet<>();



    public WorldMap (int width, int height) {
        this.width = width;
        this.height = height;
        this.pathfinder = new Pathfinder(this);
        this.entities = new HashMap<>(width * height);

        this.freeCells = new HashSet<>();
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                freeCells.add(new Position(x,y));
            }
        }

    }

    public boolean isInside(Position position) {
        return position.getX() >= 0 && position.getX() < width
                && position.getY() >= 0 && position.getY() < height;
    }

    public boolean isCellEmpty(Position position) {
        Objects.requireNonNull(position);
        return !entities.containsKey(position);
    }

    public Position getRandomFreePosition(SecureRandom random) {
        int index = random.nextInt(freeCells.size());
        Iterator<Position> iterator = freeCells.iterator();
        for (int i = 0; i < index; i++) {
            iterator.next();
        }
        return iterator.next();
    }

    public void addEntity(Entity entity) {
        Position position = entity.getPosition();
//       if (!isCellEmpty(position)) {
//          throw new IllegalArgumentException("Ячейка карты уже занята: " + position);
//       }
       if (!freeCells.contains(position)) {
           throw new IllegalArgumentException("Ячейка уже занята: " + position);
       }
        entities.put(position, entity);
        freeCells.remove(position);

        if (entity instanceof Creature creature) {
            creatureSet.add(creature);
        }
        if (entity instanceof Grass grass) {
            grassSet.add(grass);
        }
        if (entity instanceof Predator predator) {
            predatorSet.add(predator);
        }
        if (entity instanceof  Herbivore herbivore) {
            herbivoreSet.add(herbivore);
        }
    }

    public void removeEntity(Entity entity) {

        Entity removed = entities.remove(entity.getPosition());

            if (removed != null) {

                freeCells.add(entity.getPosition());

                if (removed instanceof Grass grass) {
                    grassSet.remove(grass);
                }
                if (removed instanceof Creature creature) {
                    creatureSet.remove(creature);
                }
                if (removed instanceof Predator predator) {
                    predatorSet.remove(predator);
                }
                if (removed instanceof Herbivore herbivore) {
                    herbivoreSet.remove(herbivore);
                }
            }
    }

    public void moveEntity(Creature creature, Position newPosition) {

        if (!isInside(newPosition) || !isCellEmpty(newPosition)) {
            return;
        }

        Position oldPosition = creature.getPosition();

        entities.remove(creature.getPosition());
        freeCells.add(oldPosition);

        creature.setPosition(newPosition);

        entities.put(newPosition, creature);
        freeCells.remove(newPosition);
    }

    public Entity getEntity(Position position) {
        return entities.get(position);
    }

    public Collection<Entity> getAllEntities() {
        return Collections.unmodifiableCollection(entities.values());
    }

    public Collection<Creature> getAllCreatures() {
        return Collections.unmodifiableSet(creatureSet);
    }

    public Collection<Grass> getAllGrass() {
        return Collections.unmodifiableSet(grassSet);
    }

    public boolean hasGrass() {
        return !grassSet.isEmpty();
    }

    public boolean isAlive(Creature creature) {
        return creatureSet.contains(creature);
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Pathfinder getPathfinder() {
        return pathfinder;
    }
}

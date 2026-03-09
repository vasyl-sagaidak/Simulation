package org.example.entity;

import org.example.entity.global.Creature;
import org.example.entity.global.Entity;
import org.example.entity.global.Position;
import org.example.entity.global.WorldMap;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Pathfinder {
    private final WorldMap worldMap;
    private static final int[][] DIRECTIONS = {
            {1, 0},
            {-1, 0},
            {0, 1},
            {0, -1}
    };

    public Pathfinder(WorldMap worldMap) {
        this.worldMap = worldMap;
    }

    public List<Position> findPathToNearest(WorldMap worldMap,
                                Position start,
                                Class<? extends Entity> targetType) {

        Queue<Position> queue = new ArrayDeque<>();
        Map<Position, Position> cameFrom = new HashMap<>();
        Set<Position> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {

            Position current = queue.poll();

            Entity entity = worldMap.getEntity(current);

            if (entity != null
                    && targetType.isInstance(entity)
                    && !current.equals(start)) {

                return reconstructPath(cameFrom, start, current);
            }

            for (Position neighbor : getNeighbors(current)) {

                if (visited.contains(neighbor)) {
                    continue;
                }

                Entity neighborEntity = worldMap.getEntity(neighbor);

                if (neighborEntity != null && !targetType.isInstance(neighborEntity)) {
                    continue;
                }

                visited.add(neighbor);
                queue.add(neighbor);
                cameFrom.put(neighbor, current);
            }
        }

        return List.of();
    }

    private List<Position> reconstructPath(Map<Position, Position> cameFrom,
                                           Position start,
                                           Position target) {
        List<Position> path = new ArrayList<>();

        Position current = target;

        while(!current.equals(start)) {
            path.add(current);
            current = cameFrom.get(current);
        }

        Collections.reverse(path);

        return path;
    }

    public boolean isInside(Position position) {
        int x = position.getX();
        int y = position.getY();

        return x >= 0 && x < worldMap.getWidth()
                && y >= 0 && y < worldMap.getHeight();
    }

    public List<Position> getNeighbors(Position position) {

        List<Position> neighbors = new ArrayList<>();

        for (int[] dir : DIRECTIONS) {

            Position next = new Position(
                    position.getX() + dir[0],
                    position.getY() + dir[1]
            );

            if (worldMap.isInside(next)) {
                neighbors.add(next);
            }
        }

        return neighbors;
    }
}

package org.example.visual;

import org.example.entity.Grass;
import org.example.entity.Herbivore;
import org.example.entity.Predator;
import org.example.entity.Rock;
import org.example.entity.Tree;
import org.example.entity.global.Entity;
import org.example.entity.global.Position;
import org.example.entity.global.WorldMap;

public class VisualRenderer {

    public void render (WorldMap worldMap) {

        for (int y = worldMap.getHeight() - 1; y >= 0; y--) {

            for (int x = 0; x < worldMap.getHeight(); x++) {

                Position position = new Position(x, y);

                Entity entity = worldMap.getEntity(position);

                System.out.print(getSymbol(entity) + " ");
            }

            System.out.println();
        }

        System.out.println();
    }

    private String getSymbol(Entity entity) {
        if (entity == null) {
            return ".";
        }

        if (entity instanceof Predator) {
            return "P";
        }

        if (entity instanceof Herbivore) {
            return "H";
        }

        if (entity instanceof Grass) {
            return "G";
        }

        if (entity instanceof Tree) {
            return "T";
        }

        if (entity instanceof Rock) {
            return "R";
        }

        return "?";
    }

}

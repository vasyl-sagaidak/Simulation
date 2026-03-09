package org.example.entity.global;

// Корневой абстрактный класс для всех существ и обьектов в симуляции.
public abstract class Entity {
    private Position position;

    public Entity () {};

    public Entity (Position position) {
        this.position = position;
    }

    public Position getPosition() {
        return position;
    }

    void setPosition(Position position) { // package-private
        this.position = position;
    }
}

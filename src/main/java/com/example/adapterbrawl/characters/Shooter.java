package com.example.adapterbrawl.characters;

import com.example.adapterbrawl.core.Brawler;

/** Обычный боец (реализация Target). */
public final class Shooter implements Brawler {
    private final String name;

    public Shooter(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }
        this.name = name;
    }

    @Override
    public void attack() {
        System.out.println(name + " fires bullets!");
    }

    @Override
    public void move() {
        System.out.println(name + " runs to cover.");
    }
}

package com.example.adapterbrawl.adapters;

import com.example.adapterbrawl.core.Brawler;
import com.example.adapterbrawl.adaptee.Turret;

/** Adapter — Object Adapter (композиция): реализует Target и делегирует Adaptee. */
public final class TurretAdapter implements Brawler {
    private final Turret turret;

    public TurretAdapter(Turret turret) {
        if (turret == null) throw new IllegalArgumentException("turret must not be null");
        this.turret = turret;
    }

    @Override
    public void attack() {
        turret.shoot();   // перевод attack -> shoot
    }

    @Override
    public void move() {
        turret.rotate();  // перевод move -> rotate
    }
}

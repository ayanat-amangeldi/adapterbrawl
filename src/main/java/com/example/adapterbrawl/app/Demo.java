package com.example.adapterbrawl.app;

import com.example.adapterbrawl.core.Brawler;
import com.example.adapterbrawl.characters.Shooter;
import com.example.adapterbrawl.adaptee.Turret;
import com.example.adapterbrawl.adapters.TurretAdapter;

public final class Demo {
    public static void main(String[] args) {
        Shooter colt = new Shooter("Colt");
        Turret jessieTurret = new Turret("Jessie's Turret");
        Brawler turretAdapter = new TurretAdapter(jessieTurret);

        System.out.println("The Shooter says...");
        colt.move();
        colt.attack();

        System.out.println("\nThe Turret says...");
        jessieTurret.rotate();
        jessieTurret.shoot();

        System.out.println("\nThe TurretAdapter says...");
        turretAdapter.move();
        turretAdapter.attack();
    }
}

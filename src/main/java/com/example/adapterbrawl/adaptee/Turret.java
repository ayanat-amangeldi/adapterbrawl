package com.example.adapterbrawl.adaptee;

/** Adaptee — турель с несовместимыми методами. */
public final class Turret {
    private final String label;

    public Turret(String label) {
        if (label == null || label.isBlank()) {
            throw new IllegalArgumentException("label must not be blank");
        }
        this.label = label;
    }

    public void rotate() {
        System.out.println(label + " rotates to aim.");
    }

    public void shoot() {
        System.out.println(label + " shoots a laser beam!");
    }
}

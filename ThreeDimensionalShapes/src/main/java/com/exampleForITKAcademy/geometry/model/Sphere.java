package com.exampleForITKAcademy.geometry.model;

/** Сфера */
public class Sphere implements VolumetricFigure {

    private final double radius;

    public Sphere(double radius) {
        this.radius = radius;
    }

    @Override
    public double getVolume() {
        return (4.0 / 3) * Math.pow(radius, 3);
    }

    public double getRadius() {
        return radius;
    }
}

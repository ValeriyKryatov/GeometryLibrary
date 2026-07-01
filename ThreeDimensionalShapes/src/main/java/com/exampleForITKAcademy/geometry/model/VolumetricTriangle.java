package com.exampleForITKAcademy.geometry.model;

/** Объемный треугольник */
public class VolumetricTriangle implements VolumetricFigure {

    private final double baseSideA;
    private final double baseSideB;
    private final double baseSideC;
    private final double height;

    public VolumetricTriangle(double baseSideA, double baseSideB, double baseSideC, double height) {
        this.baseSideA = baseSideA;
        this.baseSideB = baseSideB;
        this.baseSideC = baseSideC;
        this.height = height;
    }

    @Override
    public double getVolume() {
        double p = (baseSideA + baseSideB + baseSideC) / 2;
        double baseArea = Math.sqrt(p * (p - baseSideA) * (p - baseSideB) * (p - baseSideC));
        return baseArea * height;
    }

    public double getSurfaceArea() {
        double p = (baseSideA + baseSideB + baseSideC) / 2;
        double baseArea = Math.sqrt(p * (p - baseSideA) * (p - baseSideB) * (p - baseSideC));
        double basesArea = 2 * baseArea;

        double perimeter = baseSideA + baseSideB + baseSideC;
        double lateralArea = perimeter * height;
        return basesArea + lateralArea;
    }

    public double getBaseSideA() {
        return baseSideA;
    }

    public double getBaseSideB() {
        return baseSideB;
    }

    public double getBaseSideC() {
        return baseSideC;
    }

    public double getHeight() {
        return height;
    }
}

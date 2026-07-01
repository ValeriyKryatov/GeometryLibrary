package com.exampleForITKAcademy.geometry.model;

/**
 * Сервис вычисления площади и периметра геометрических фигур
 */
public interface GeometricFigure {

    /** Метод вычисления площади */
    double calculateArea();

    /** Метод вычисления периметра */
    double calculatePerimeter();
}

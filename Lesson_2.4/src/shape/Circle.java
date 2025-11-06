package shape;

import java.awt.*;

/**
 * Класс Круг, реализует интерфейс Shape
 */
public class Circle implements Shape {
    private final double radius;
    private final Color fillColor;
    private final Color borderColor;

    public Circle(double radius, Color fillColor, Color borderColor) {
        this.radius = radius;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public Color getFillColor() {
        return fillColor;
    }

    @Override
    public Color getBorderColor() {
        return borderColor;
    }

    // Геттер для радиуса
    public double getRadius() {
        return radius;
    }
}
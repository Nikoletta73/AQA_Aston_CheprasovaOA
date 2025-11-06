package shape;

import java.awt.*;

/**
 * Класс Треугольник, реализует интерфейс Shape
 * Предполагается, что треугольник равносторонний для простоты
 */
public class Triangle implements Shape {
    private final double side;
    private final Color fillColor;
    private final Color borderColor;

    public Triangle(double side, Color fillColor, Color borderColor) {
        this.side = side;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    @Override
    public double calculateArea() {
        // Формула площади равностороннего треугольника
        return (Math.sqrt(3) / 4) * side * side;
    }

    @Override
    public double calculatePerimeter() {
        return 3 * side;
    }

    @Override
    public Color getFillColor() {
        return fillColor;
    }

    @Override
    public Color getBorderColor() {
        return borderColor;
    }

    // Геттер для стороны треугольника
    public double getSide() {
        return side;
    }
}

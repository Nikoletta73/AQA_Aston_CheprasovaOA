package shape;

import java.awt.*;

/**
 * Класс Прямоугольник, реализует интерфейс Shape
 */
public class Rectangle implements Shape {
    private final double width;
    private final double height;
    private final Color fillColor;
    private final Color borderColor;

    public Rectangle(double width, double height, Color fillColor, Color borderColor) {
        this.width = width;
        this.height = height;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    @Override
    public double calculateArea() {
        return width * height;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * (width + height);
    }

    @Override
    public Color getFillColor() {
        return fillColor;
    }

    @Override
    public Color getBorderColor() {
        return borderColor;
    }

    // Геттеры для ширины и высоты
    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}

package shape;

import java.awt.*;

/**
 * Интерфейс для геометрических фигур
 * Содержит методы для расчета периметра, площади и получения цветов
 */
public interface Shape {

    /**
     * Расчет площади фигуры
     * @return площадь фигуры
     */
    double calculateArea();

    /**
     * Расчет периметра фигуры
     * @return периметр фигуры
     */
    double calculatePerimeter();

    /**
     * Получение цвета заливки фигуры
     * @return цвет заливки
     */
    Color getFillColor();

    /**
     * Получение цвета границы фигуры
     * @return цвет границы
     */
    Color getBorderColor();

    /**
     * Дефолтный метод для вывода информации о фигуре
     */
    default void printInfo() {
        System.out.println("Периметр: " + String.format("%.2f", calculatePerimeter()) +
                ", Площадь: " + String.format("%.2f", calculateArea()) +
                ", Цвет фона: " + getFillColor() +
                ", Цвет границ: " + getBorderColor());
    }
}

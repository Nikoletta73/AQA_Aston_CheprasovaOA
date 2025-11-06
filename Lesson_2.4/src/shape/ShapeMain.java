package shape;

import java.awt.*;
/**
 * Главный класс для демонстрации работы с геометрическими фигурами
 */
public class ShapeMain { public static void main(String[] args) {
        System.out.println("=== ДЕМОНСТРАЦИЯ ГЕОМЕТРИЧЕСКИХ ФИГУР ===\n");

        // Создаем различные фигуры с разными цветами
        Circle circle = new Circle(5.0, Color.RED, Color.BLACK);
        Rectangle rectangle = new Rectangle(4.0, 6.0, Color.BLUE, Color.DARK_GRAY);
        Triangle triangle = new Triangle(3.0, Color.GREEN, Color.BLACK);

        // Выводим информацию о фигурах с помощью дефолтного метода интерфейса
        System.out.println("Круг:");
        circle.printInfo();

        System.out.println("\nПрямоугольник:");
        rectangle.printInfo();

        System.out.println("\nТреугольник:");
        triangle.printInfo();

        // Демонстрация работы с массивом фигур (полиморфизм)
        System.out.println("\n=== ОБРАБОТКА ФИГУР ЧЕРЕЗ МАССИВ ===");
        Shape[] shapes = {circle, rectangle, triangle};

        for (Shape shape : shapes) {
            shape.printInfo();
        }

        // Дополнительная демонстрация конкретных характеристик
        System.out.println("\n=== ДОПОЛНИТЕЛЬНЫЕ ХАРАКТЕРИСТИКИ ===");
        System.out.println("Круг - радиус: " + circle.getRadius());
        System.out.println("Прямоугольник - ширина: " + rectangle.getWidth() + ", высота: " + rectangle.getHeight());
        System.out.println("Треугольник - сторона: " + triangle.getSide());
    }
}

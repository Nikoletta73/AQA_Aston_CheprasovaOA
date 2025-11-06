/**
 * Главный класс для демонстрации работы всех заданий
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Домашнее задание к Лекции 2.3 ===");

        // 1. Создание класса Товар и демонстрация работы
        System.out.println("\n1. Создание класса Товар:");
        // Создаем объект товара с заполнением всех полей
        Product product1 = new Product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5599, true);
        // Вызываем метод вывода информации в консоль
        product1.printInfo();

        // 2. Создание массива из 5 товаров
        System.out.println("\n2. Массив из 5 товаров:");
        // Объявляем массив объектов Product размером 5
        Product[] productsArray = new Product[5];

        // Заполняем массив объектами Product
        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5599, true);
        productsArray[1] = new Product("iPhone 16 Pro", "15.01.2025",
                "Apple Inc.", "USA", 6199, false);
        productsArray[2] = new Product("Xiaomi 14", "10.12.2024",
                "Xiaomi Corporation", "China", 2999, true);
        productsArray[3] = new Product("MacBook Air M3", "20.03.2025",
                "Apple Inc.", "USA", 4599, false);
        productsArray[4] = new Product("Sony WH-1000XM5", "05.11.2024",
                "Sony Corporation", "Japan", 1899, true);

        // Вывод информации о всех товарах в массиве
        System.out.println("\n--- Информация о всех товарах в массиве ---");
        for (int i = 0; i < productsArray.length; i++) {
            System.out.println("\nТовар " + (i + 1) + ":");
            productsArray[i].printInfo(); // Вызов метода для каждого товара
        }

        // 3. Создание класса Park с внутренним классом
        System.out.println("\n3. Класс Park с внутренним классом:");
        // Создаем объект парка
        Park disneyland = new Park("Disneyland");

        // Добавляем аттракционы в парк
        disneyland.addAttraction("Space Mountain", "10:00-22:00", 45.50);
        disneyland.addAttraction("Pirates of the Caribbean", "09:30-21:30", 35.00);
        disneyland.addAttraction("Big Thunder Mountain", "10:15-22:15", 40.00);
        disneyland.addAttraction("It's a Small World", "09:00-21:00", 25.50);

        // Вывод информации о парке и аттракционах
        disneyland.printParkInfo();

        // Демонстрация работы с внутренним классом
        System.out.println("\nДемонстрация работы с внутренним классом:");
        // Создаем объект внутреннего класса Attraction напрямую (только для статического внутреннего класса)
        Park.Attraction firstAttraction = new Park.Attraction("Test Attraction", "00:00-24:00", 100.0);
        System.out.println("Создан тестовый аттракцион: " + firstAttraction.getInfo());
    }
}
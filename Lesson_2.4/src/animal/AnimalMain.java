package animal;
/**
 * Главный класс для демонстрации работы с животными
 */
public class AnimalMain { public static void main(String[] args) {
    System.out.println("=== ДЕМОНСТРАЦИЯ РАБОТЫ С ЖИВОТНЫМИ ===\n");

    // Создаем животных
    Dog dog1 = new Dog("Бобик");
    Dog dog2 = new Dog("Шарик");
    Cat cat1 = new Cat("Мурзик");
    Cat cat2 = new Cat("Барсик");
    Cat cat3 = new Cat("Васька");

    // Тестируем бег и плавание для всех собак
    System.out.println("--- Тестирование бега и плавания ---");

    // Тестируем первую собаку
    dog1.run(300);
    dog1.run(600); // Превышение лимита
    dog1.swim(5);
    dog1.swim(15); // Превышение лимита

    // Тестируем вторую собаку (теперь используется)
    System.out.println("\n--- Тестирование второй собаки ---");
    dog2.run(450);
    dog2.run(550); // Превышение лимита
    dog2.swim(8);
    dog2.swim(12); // Превышение лимита

    // Тестируем котов
    System.out.println("\n--- Тестирование котов ---");
    cat1.run(150);
    cat1.run(250); // Превышение лимита
    cat1.swim(10); // Кот не умеет плавать

    cat2.run(100);
    cat3.run(200);

    // Демонстрация питания котов из миски
    System.out.println("\n--- Демонстрация питания котов ---");

    // Создаем миску с едой
    Bowl bowl = new Bowl(20);
    bowl.printInfo();

    // Создаем массив котов
    Cat[] cats = {cat1, cat2, cat3};

    // Пытаемся накормить всех котов
    System.out.println("\nПытаемся накормить котов:");
    for (Cat cat : cats) {
        cat.eat(bowl, 10); // Каждый кот хочет съесть 10 единиц
    }

    // Проверяем сытость котов
    System.out.println("\nСостояние сытости котов:");
    for (Cat cat : cats) {
        System.out.println(cat.name + ": " + (cat.isFull() ? "сыт" : "голоден"));
    }

    // Добавляем еду в миску и снова кормим
    System.out.println("\nДобавляем еду в миску:");
    bowl.addFood(25);

    // Делаем котов снова голодными и кормим
    System.out.println("\nСнова пытаемся накормить голодных котов:");
    for (Cat cat : cats) {
        cat.setHungry(); // Делаем голодными
        cat.eat(bowl, 10);
    }

    // Финальная проверка сытости
    System.out.println("\nФинальное состояние сытости котов:");
    for (Cat cat : cats) {
        System.out.println(cat.name + ": " + (cat.isFull() ? "сыт" : "голоден"));
    }

    bowl.printInfo();

    // Выводим статистику по созданным животным
    System.out.println("\n=== СТАТИСТИКА ===");
    System.out.println("Всего животных: " + Animal.getAnimalCount());
    System.out.println("Собак: " + Animal.getDogCount());
    System.out.println("Котов: " + Animal.getCatCount());

    // Дополнительная демонстрация разных сценариев
    System.out.println("\n=== ДОПОЛНИТЕЛЬНЫЕ ТЕСТЫ ===");

    // Тест с недостаточным количеством еды
    Bowl smallBowl = new Bowl(5);
    Cat testCat = new Cat("Тестовый кот");
    testCat.eat(smallBowl, 10); // Не хватит еды
    System.out.println(testCat.name + " сыт: " + testCat.isFull());

    // Тест с отрицательным количеством еды
    Bowl negativeBowl = new Bowl(-10); // Автоматически станет 0
    negativeBowl.printInfo();
    }
}

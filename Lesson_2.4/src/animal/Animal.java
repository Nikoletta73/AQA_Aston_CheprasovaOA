package animal;

/**
 * Базовый класс для всех животных
 * Содержит общие свойства и методы для животных
 */
public class Animal {
    // Статические счетчики для подсчета созданных объектов
    private static int animalCount = 0;
    private static int dogCount = 0;
    private static int catCount = 0;

    protected String name;
    protected int maxRunDistance;
    protected int maxSwimDistance;

    public Animal(String name, int maxRunDistance, int maxSwimDistance) {
        this.name = name;
        this.maxRunDistance = maxRunDistance;
        this.maxSwimDistance = maxSwimDistance;
        animalCount++; // Увеличиваем счетчик при создании животного
    }

    /**
     * Метод для бега животного
     * @param distance - дистанция для бега
     */
    public void run(int distance) {
        if (distance <= maxRunDistance && distance > 0) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не может пробежать " + distance + " м.");
        }
    }

    /**
     * Метод для плавания животного
     * @param distance - дистанция для плавания
     */
    public void swim(int distance) {
        if (maxSwimDistance == 0) {
            System.out.println(name + " не умеет плавать.");
        } else if (distance <= maxSwimDistance && distance > 0) {
            System.out.println(name + " проплыл " + distance + " м.");
        } else {
            System.out.println(name + " не может проплыть " + distance + " м.");
        }
    }

    // Статические методы для получения счетчиков
    public static int getAnimalCount() { return animalCount; }
    public static int getDogCount() { return dogCount; }
    public static int getCatCount() { return catCount; }

    // Методы для увеличения счетчиков конкретных животных
    protected static void incrementDogCount() { dogCount++; }
    protected static void incrementCatCount() { catCount++; }
}
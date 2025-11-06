package animal;

/**
 * Класс Собака, наследуется от Animal
 * Ограничения: бег - 500м, плавание - 10м
 */
public class Dog extends Animal {

    public Dog(String name) {
        super(name, 500, 10); // Вызов конструктора родителя с ограничениями
        incrementDogCount(); // Увеличиваем счетчик собак
    }

    @Override
    public void run(int distance) {
        if (distance <= maxRunDistance && distance > 0) {
            System.out.println(name + " пробежал " + distance + " м. (собака)");
        } else {
            System.out.println(name + " не может пробежать " + distance + " м. Максимум для собаки: " + maxRunDistance + " м.");
        }
    }

    @Override
    public void swim(int distance) {
        if (distance <= maxSwimDistance && distance > 0) {
            System.out.println(name + " проплыл " + distance + " м. (собака)");
        } else {
            System.out.println(name + " не может проплыть " + distance + " м. Максимум для собаки: " + maxSwimDistance + " м.");
        }
    }
}
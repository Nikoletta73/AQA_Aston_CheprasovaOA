package animal;

/**
 * Класс Кот, наследуется от Animal
 * Ограничения: бег - 200м, плавание - 0м (не умеет)
 * Добавлено поле сытости и функционал питания из миски
 */
public class Cat extends Animal {
    private boolean isFull; // Сытость кота

    public Cat(String name) {
        super(name, 200, 0); // Коты не умеют плавать
        this.isFull = false; // При создании кот голоден
        incrementCatCount(); // Увеличиваем счетчик котов
    }

    @Override
    public void run(int distance) {
        if (distance <= maxRunDistance && distance > 0) {
            System.out.println(name + " пробежал " + distance + " м. (кот)");
        } else {
            System.out.println(name + " не может пробежать " + distance + " м. Максимум для кота: " + maxRunDistance + " м.");
        }
    }

    @Override
    public void swim(int distance) {
        System.out.println(name + " не умеет плавать! (кот)");
    }

    /**
     * Метод для питания кота из миски
     * @param bowl - миска, из которой кот пытается покушать
     * @param foodAmount - количество еды, которое кот хочет съесть
     */
    public void eat(Bowl bowl, int foodAmount) {
        if (bowl.decreaseFood(foodAmount)) {
            this.isFull = true;
            System.out.println(name + " покушал " + foodAmount + " единиц еды и теперь сыт.");
        } else {
            System.out.println(name + " не смог покушать. В миске недостаточно еды.");
        }
    }

    // Геттер для проверки сытости
    public boolean isFull() {
        return isFull;
    }

    // Метод чтобы сделать кота голодным (для тестирования)
    public void setHungry() {
        this.isFull = false;
    }
}

package animal;

/**
 * Класс Миска для еды
 * Контролирует количество еды и предотвращает отрицательные значения
 */
public class Bowl {
    private int foodAmount; // Текущее количество еды в миске

    public Bowl(int initialFood) {
        // Защита от отрицательного начального количества
        this.foodAmount = Math.max(initialFood, 0);
    }

    /**
     * Уменьшает количество еды в миске
     * @param amount - количество еды для уменьшения
     * @return true если операция успешна, false если недостаточно еды
     */
    public boolean decreaseFood(int amount) {
        if (amount <= foodAmount && amount > 0) {
            foodAmount -= amount;
            return true;
        }
        return false;
    }

    /**
     * Добавляет еду в миску
     * @param amount - количество еды для добавления
     */
    public void addFood(int amount) {
        if (amount > 0) {
            foodAmount += amount;
            System.out.println("В миску добавлено " + amount + " единиц еды. Теперь в миске: " + foodAmount);
        }
    }

     /**
     * Выводит информацию о состоянии миски
     */
    public void printInfo() {
        System.out.println("В миске " + foodAmount + " единиц еды.");
    }
}

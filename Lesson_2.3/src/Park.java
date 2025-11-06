/**
 * 3. Класс Park с внутренним классом
 * Используется для хранения информации об аттракционах
 */
public class Park {
    private final String parkName;        // Название парка
    private Attraction[] attractions;     // Массив аттракционов
    private int attractionCount;          // Счетчик аттракционов

    /**
     * Конструктор парка
     * @param parkName название парка
     */
    public Park(String parkName) {
        this.parkName = parkName;
        this.attractions = new Attraction[10]; // Начальный размер массива
        this.attractionCount = 0;
    }

    /**
     * Метод для добавления аттракциона в парк
     * @param name название аттракциона
     * @param workingHours время работы
     * @param price стоимость
     */
    public void addAttraction(String name, String workingHours, double price) {
        // Проверяем, нужно ли увеличивать массив
        if (attractionCount >= attractions.length) {
            // Увеличиваем массив при необходимости в 2 раза
            Attraction[] newArray = new Attraction[attractions.length * 2];
            System.arraycopy(attractions, 0, newArray, 0, attractions.length);
            attractions = newArray;
        }
        // Добавляем новый аттракцион в массив
        attractions[attractionCount] = new Attraction(name, workingHours, price);
        attractionCount++;
    }

    /**
     * Метод для вывода информации о парке и всех аттракционах
     */
    public void printParkInfo() {
        System.out.println("Парк: " + parkName);
        System.out.println("Количество аттракционов: " + attractionCount);
        System.out.println("\nСписок аттракционов:");

        // Выводим информацию о каждом аттракционе
        for (int i = 0; i < attractionCount; i++) {
            System.out.println((i + 1) + ". " + attractions[i].getInfo());
        }
    }

    /**
     * Внутренний статический класс для хранения информации об аттракционах
     * Содержит: название аттракциона, время работы, стоимость
     * Статический класс, так как не зависит от экземпляра внешнего класса
     */
    public static class Attraction {
        private final String attractionName;    // Название аттракциона
        private final String workingHours;      // Время работы аттракциона
        private final double price;             // Стоимость посещения

        /**
         * Конструктор аттракциона
         * @param attractionName название аттракциона
         * @param workingHours время работы
         * @param price стоимость
         */
        public Attraction(String attractionName, String workingHours, double price) {
            this.attractionName = attractionName;
            this.workingHours = workingHours;
            this.price = price;
        }

        /**
         * Метод для получения форматированной информации об аттракционе
         * @return строка с информацией об аттракционе
         */
        public String getInfo() {
            return attractionName + " | Время работы: " + workingHours + " | Стоимость: " + price + " руб.";
        }
    }
}
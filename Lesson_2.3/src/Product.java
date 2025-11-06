/**
 * 1. Класс "Товар"
 * Содержит поля: название, дата производства, производитель,
 * страна происхождения, цена, состояние бронирования покупателем
 */
public class Product {
    // Поля класса (сделаны final, так как не меняются после создания)
    private final String name;                    // Название товара
    private final String productionDate;          // Дата производства
    private final String manufacturer;           // Производитель
    private final String countryOfOrigin;        // Страна происхождения
    private final double price;                  // Цена товара
    private final boolean isReserved;            // Состояние бронирования покупателем

    /**
     * Конструктор класса - заполняет все поля при создании объекта
     * @param name название товара
     * @param productionDate дата производства
     * @param manufacturer производитель
     * @param countryOfOrigin страна происхождения
     * @param price цена товара
     * @param isReserved состояние бронирования
     */
    public Product(String name, String productionDate, String manufacturer,
                   String countryOfOrigin, double price, boolean isReserved) {
        this.name = name;
        this.productionDate = productionDate;
        this.manufacturer = manufacturer;
        this.countryOfOrigin = countryOfOrigin;
        this.price = price;
        this.isReserved = isReserved;
    }

    /**
     * Метод выводит информацию об объекте в консоль
     */
    public void printInfo() {
        System.out.println("Название: " + name);
        System.out.println("Дата производства: " + productionDate);
        System.out.println("Производитель: " + manufacturer);
        System.out.println("Страна происхождения: " + countryOfOrigin);
        System.out.println("Цена: " + price + " руб.");
        System.out.println("Забронирован: " + (isReserved ? "Да" : "Нет"));
    }
}
package PhoneDirectory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Класс Телефонный справочник
class PhoneDirectory {
    // Используем HashMap для хранения данных: ключ - фамилия, значение - список телефонов
    private final Map<String, List<String>> directory;

    // Конструктор инициализирует пустой справочник
    public PhoneDirectory() {
        directory = new HashMap<>();
    }

    // Метод для добавления записи в справочник
    public void add(String lastName, String phoneNumber) {
        // Если фамилии еще нет в справочнике, создание новой записи
        if (!directory.containsKey(lastName)) {
            directory.put(lastName, new ArrayList<>());
        }
        // Добавление телефонного номера к существующей фамилии
        directory.get(lastName).add(phoneNumber);
        System.out.println("Добавлена запись: " + lastName + " - " + phoneNumber);
    }

    // Метод для поиска телефонных номеров по фамилии
    public List<String> get(String lastName) {
        // Возвращение списка телефонов для фамилии или пустой список, если фамилия не найдена
        return directory.getOrDefault(lastName, new ArrayList<>());
    }

    // Метод для вывода всего справочника
    public void printAll() {
        System.out.println("Телефонный справочник:");
        for (Map.Entry<String, List<String>> entry : directory.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}

package PhoneDirectory;

import java.util.List;

public class PhoneDirectoryDemo {
    public static void main(String[] args) {
        // Создание экземпляра телефонного справочника
        PhoneDirectory phoneBook = new PhoneDirectory();

        // Добавление записи в справочник
        phoneBook.add("Иванов", "+7-123-456-7890");
        phoneBook.add("Петров", "+7-987-654-3210");
        phoneBook.add("Иванов", "+7-111-222-3333"); // Однофамилец
        phoneBook.add("Сидорова", "+7-555-666-7777");

        System.out.println();

        // Вывод всего справочника
        phoneBook.printAll();

        System.out.println("\n--- Поиск по фамилиям ---");

        // Поиск телефонов по фамилии
        String[] searchNames = {"Иванов", "Петров", "Кузнецов"};

        for (String name : searchNames) {
            List<String> phones = phoneBook.get(name);
            if (phones.isEmpty()) {
                System.out.println("Фамилия '" + name + "' не найдена в справочнике.");
            } else {
                System.out.println("Телефоны для '" + name + "': " + phones);
            }
        }
    }
}

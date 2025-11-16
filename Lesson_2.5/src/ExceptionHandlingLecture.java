public class ExceptionHandlingLecture {

    /**
     * Метод для демонстрации генерации и обработки ArrayIndexOutOfBoundsException
     */
    public static void demonstrateArrayIndexOutOfBounds() {
        System.out.println("\n=== Демонстрация ArrayIndexOutOfBoundsException ===");

        int[] numbers = {1, 2, 3, 4, 5}; // Создание массива из 5 элементов

        try {
            System.out.println("Попытка доступа к элементам массива:");

            // Доступ к допустимому индексу
            System.out.println("numbers[2] = " + numbers[2]);

            // Попытка доступа к несуществующему индексу - вызовет исключение
            System.out.println("numbers[10] = " + numbers[10]);

        } catch (ArrayIndexOutOfBoundsException e) {
            // Обработка исключения выхода за границы массива
            System.out.println("Поймано ArrayIndexOutOfBoundsException: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Обработка пользовательских исключений ===");

        // Тест 1: Корректный массив
        String[][] correctArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        // Тест 2: Массив с неверным размером (3x3 вместо 4x4)
        String[][] wrongSizeArray = {
                {"1", "2", "3"},
                {"4", "5", "6"},
                {"7", "8", "9"}
        };

        // Тест 3: Массив с нечисловыми данными
        String[][] wrongDataArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "abc", "12"},
                {"13", "14", "15", "16"}
        };

        // Тест корректного массива
        System.out.println("\n1. Тестируем корректный массив:");
        try {
            int result = ArrayProcessor.sumArrayElements(correctArray);
            System.out.println("Успех! Сумма элементов: " + result);
        } catch (MyArraySizeException e) {
            System.out.println("Поймано MyArraySizeException: " + e.getMessage());
        } catch (MyArrayDataException e) {
            System.out.println("Поймано MyArrayDataException: " + e.getMessage());
        }

        // Тести массива с неверным размером
        System.out.println("\n2. Тестируем массив с неверным размером:");
        try {
            int result = ArrayProcessor.sumArrayElements(wrongSizeArray);
            System.out.println("Сумма элементов: " + result);
        } catch (MyArraySizeException e) {
            System.out.println("Поймано MyArraySizeException: " + e.getMessage());
        } catch (MyArrayDataException e) {
            System.out.println("Поймано MyArrayDataException: " + e.getMessage());
        }

        // Тест массива с нечисловыми данными
        System.out.println("\n3. Тестируем массив с нечисловыми данными:");
        try {
            int result = ArrayProcessor.sumArrayElements(wrongDataArray);
            System.out.println("Сумма элементов: " + result);
        } catch (MyArraySizeException e) {
            System.out.println("Поймано MyArraySizeException: " + e.getMessage());
        } catch (MyArrayDataException e) {
            System.out.println("Поймано MyArrayDataException: " + e.getMessage());
        }

        // Демонстрация обработки ArrayIndexOutOfBoundsException
        demonstrateArrayIndexOutOfBounds();
    }
}
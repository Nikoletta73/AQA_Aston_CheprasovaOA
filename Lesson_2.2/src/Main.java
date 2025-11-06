public class Main {

    public static void main(String[] args) {
        System.out.println("=== Домашнее задание к Лекции 2.2 ===");

        // 1. Метод printThreeWords()
        System.out.println("\n1. Метод printThreeWords():");
        printThreeWords();

        // 2. Метод checkSumSign()
        System.out.println("\n2. Метод checkSumSign():");
        checkSumSign(5, -3);  // Отрицательная сумма
        checkSumSign(10, 5);  // Положительная сумма

        // 3. Метод printColor()
        System.out.println("\n3. Метод printColor():");
        printColor(-5);   // Красный
        printColor(75);   // Желтый
        printColor(150);  // Зеленый

        // 4. Метод compareNumbers()
        System.out.println("\n4. Метод compareNumbers():");
        compareNumbers(7, 12);   // a < b
        compareNumbers(15, 10);  // a >= b
        compareNumbers(5, 5);    // a >= b

        // 5. Метод проверки суммы
        System.out.println("\n5. Проверка суммы в диапазоне 10-20:");
        System.out.println("Сумма 5 и 7: " + checkSumInRange(5, 7));
        System.out.println("Сумма 10 и 10: " + checkSumInRange(10, 10));
        System.out.println("Сумма 15 и 10: " + checkSumInRange(15, 10));

        // 6. Метод проверки положительности числа
        System.out.println("\n6. Проверка положительности числа:");
        printNumberSign(5);
        printNumberSign(-3);
        printNumberSign(0);

        // 7. Метод проверки отрицательности числа
        System.out.println("\n7. Проверка отрицательности числа:");
        System.out.println("Число -5 отрицательное: " + isNegative(-5));
        System.out.println("Число 0 отрицательное: " + isNegative(0));
        System.out.println("Число 10 отрицательное: " + isNegative(10));

        // 8. Метод печати строки несколько раз
        System.out.println("\n8. Печать строки несколько раз:");
        printStringMultipleTimes("Hello Java!", 3);

        // 9. Метод проверки високосного года
        System.out.println("\n9. Проверка високосного года:");
        System.out.println("2020 год високосный: " + isLeapYear(2020));
        System.out.println("2021 год високосный: " + isLeapYear(2021));
        System.out.println("2000 год високосный: " + isLeapYear(2000));
        System.out.println("1900 год високосный: " + isLeapYear(1900));

        // 10. Инвертирование массива
        System.out.println("\n10. Инвертирование массива:");
        int[] array1 = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};
        System.out.print("Исходный массив: ");
        printArray(array1);
        invertArray(array1);
        System.out.print("Инвертированный массив: ");
        printArray(array1);

        // 11. Заполнение массива числами от 1 до 100
        System.out.println("\n11. Массив от 1 до 100:");
        int[] array100 = createArray1To100();
        System.out.print("Первые 10 элементов: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(array100[i] + " ");
        }
        System.out.println("...");

        // 12. Умножение чисел меньше 6 на 2
        System.out.println("\n12. Умножение чисел меньше 6 на 2:");
        int[] array2 = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        System.out.print("Исходный массив: ");
        printArray(array2);
        multiplyLessThan6(array2);
        System.out.print("Преобразованный массив: ");
        printArray(array2);

        // 13. Заполнение диагоналей матрицы
        System.out.println("\n13. Заполнение диагоналей матрицы:");
        int[][] matrix = createSquareMatrix(5);
        printMatrix(matrix);

        // 14. Создание массива с одинаковыми значениями
        System.out.println("\n14. Массив с одинаковыми значениями:");
        int[] sameValueArray = createArrayWithSameValues(5, 42);
        System.out.print("Массив: ");
        printArray(sameValueArray);
    }

    // 1. Метод для печати трех слов в столбец
    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    // 2. Метод проверки знака суммы (ИСПРАВЛЕНО: добавлены параметры)
    public static void checkSumSign(int a, int b) {
        int sum = a + b;

        if (sum >= 0) {
            System.out.println("Сумма " + a + " + " + b + " = " + sum + " положительная");
        } else {
            System.out.println("Сумма " + a + " + " + b + " = " + sum + " отрицательная");
        }
    }

    // 3. Метод определения цвета по значению (ИСПРАВЛЕНО: добавлен параметр)
    public static void printColor(int value) {
        if (value <= 0) {
            System.out.println("Значение " + value + ": Красный");
        } else if (value <= 100) {
            System.out.println("Значение " + value + ": Желтый");
        } else {
            System.out.println("Значение " + value + ": Зеленый");
        }
    }

    // 4. Метод сравнения двух чисел (ИСПРАВЛЕНО: добавлены параметры)
    public static void compareNumbers(int a, int b) {
        if (a >= b) {
            System.out.println(a + " >= " + b);
        } else {
            System.out.println(a + " < " + b);
        }
    }

    // 5. Метод проверки суммы в диапазоне от 10 до 20
    public static boolean checkSumInRange(int a, int b) {
        int sum = a + b;
        return sum >= 10 && sum <= 20;
    }

    // 6. Метод печати знака числа
    public static void printNumberSign(int number) {
        if (number >= 0) {
            System.out.println(number + " - положительное число");
        } else {
            System.out.println(number + " - отрицательное число");
        }
    }

    // 7. Метод проверки отрицательности числа
    public static boolean isNegative(int number) {
        return number < 0;
    }

    // 8. Метод печати строки несколько раз
    public static void printStringMultipleTimes(String text, int count) {
        for (int i = 0; i < count; i++) {
            System.out.println(text);
        }
    }

    // 9. Метод проверки високосного года
    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    // 10. Метод инвертирования массива
    public static void invertArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            array[i] = (array[i] == 0) ? 1 : 0;
        }
    }

    // 11. Метод создания массива от 1 до 100
    public static int[] createArray1To100() {
        int[] array = new int[100];
        for (int i = 0; i < array.length; i++) {
            array[i] = i + 1;
        }
        return array;
    }

    // 12. Метод умножения чисел меньше 6 на 2
    public static void multiplyLessThan6(int[] array) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] < 6) {
                array[i] *= 2;
            }
        }
    }

    // 13. Метод создания квадратной матрицы с диагоналями
    public static int[][] createSquareMatrix(int size) {
        int[][] matrix = new int[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (i == j || i == size - 1 - j) {
                    matrix[i][j] = 1;
                } else {
                    matrix[i][j] = 0;
                }
            }
        }
        return matrix;
    }

    // 14. Метод создания массива с одинаковыми значениями
    public static int[] createArrayWithSameValues(int len, int initialValue) {
        int[] array = new int[len];
        for (int i = 0; i < len; i++) {
            array[i] = initialValue;
        }
        return array;
    }

    // Вспомогательный метод для печати массива
    public static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    // Вспомогательный метод для печати матрицы
    public static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}
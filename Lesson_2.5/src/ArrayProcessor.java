public class ArrayProcessor {

    /**
     * Метод для суммирования всех элементов двумерного массива
     */
    public static int sumArrayElements(String[][] array) throws MyArraySizeException, MyArrayDataException {
        // Проверка размера массива
        validateArraySize(array);

        // Вычисление суммуы элементов
        return calculateSum(array);
    }

    /**
     * Проверка, что массив имеет размер 4x4
     * @param array массив для проверки
     * @throws MyArraySizeException если размер массива не 4x4
     */
    private static void validateArraySize(String[][] array) throws MyArraySizeException {
        // Проверка, что массив существует
        if (array == null) {
            throw new MyArraySizeException("Массив не может быть null");
        }

        // Проверка количества строк (должно быть 4)
        if (array.length != 4) {
            throw new MyArraySizeException("Массив должен иметь 4 строки, но имеет: " + array.length);
        }

        // Проверяка длины каждой строки (должно быть по 4 элемента)
        for (int i = 0; i < array.length; i++) {
            if (array[i] == null) {
                throw new MyArraySizeException("Строка " + i + " не может быть null");
            }
            if (array[i].length != 4) {
                throw new MyArraySizeException("Строка " + i + " должна иметь 4 элемента, но имеет: " + array[i].length);
            }
        }
    }

    /**
     * Вычисление суммы всех элементов массива, преобразуя их в int
     * @param array массив для обработки
     * @return сумма всех элементов
     * @throws MyArrayDataException если элемент нельзя преобразовать в число
     */
    private static int calculateSum(String[][] array) throws MyArrayDataException {
        int sum = 0; // Переменная для хранения суммы

        // Проход по всем элементам массива
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                // Преобразование элемента в число и добавление к сумме
                sum += convertToInt(array[i][j], i, j);
            }
        }

        return sum; // Возвращение суммы
    }

    /**
     * Преобразование строки в int с обработкой ошибок
     * @param value строковое значение для преобразования
     * @param rowIndex индекс строки для сообщения об ошибке
     * @param colIndex индекс столбца для сообщения об ошибке
     * @return числовое значение
     * @throws MyArrayDataException если преобразование не удалось
     */
    private static int convertToInt(String value, int rowIndex, int colIndex) throws MyArrayDataException {
        try {
            // Попытка преобразовать строку в число
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            // Если не удалось, применение нашего исключения
            throw new MyArrayDataException("Неверные данные в ячейке [" + rowIndex + "][" + colIndex + "]: '" + value + "'");
        }
    }
}
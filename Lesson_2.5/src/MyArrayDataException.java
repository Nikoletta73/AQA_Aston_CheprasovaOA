// Пользовательское исключение для неверных данных в массиве
public class MyArrayDataException extends Exception {
    public MyArrayDataException(String message) {
        super(message);
    }
}
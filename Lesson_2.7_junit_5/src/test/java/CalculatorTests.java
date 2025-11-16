import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTests {

    // Тесты для факториала
    @Test
    void testFactorial() {
        Assertions.assertEquals(1, FactorialCalculator.factorial(0));
        Assertions.assertEquals(1, FactorialCalculator.factorial(1));
        Assertions.assertEquals(2, FactorialCalculator.factorial(2));
        Assertions.assertEquals(6, FactorialCalculator.factorial(3));
        Assertions.assertEquals(24, FactorialCalculator.factorial(4));
        Assertions.assertEquals(120, FactorialCalculator.factorial(5));
    }

    @Test
    void testFactorialNegative() {
        assertThrows(IllegalArgumentException.class, () -> FactorialCalculator.factorial(-1));
    }

    // Тесты для площади треугольника
    @Test
    void testTriangleArea() {
        Assertions.assertEquals(10.0, TriangleAreaCalculator.calculateArea(5, 4));
        Assertions.assertEquals(25.0, TriangleAreaCalculator.calculateArea(10, 5));
    }

    @Test
    void testTriangleAreaBySides() {
        Assertions.assertEquals(6.0, TriangleAreaCalculator.calculateAreaBySides(3, 4, 5), 0.001);
    }

    @Test
    void testTriangleAreaInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> TriangleAreaCalculator.calculateArea(0, 5));
    }

    // Тесты для арифметических операций
    @Test
    void testArithmeticOperations() {
        Assertions.assertEquals(15, ArithmeticOperations.add(10, 5));
        Assertions.assertEquals(5, ArithmeticOperations.subtract(10, 5));
        Assertions.assertEquals(50, ArithmeticOperations.multiply(10, 5));
        Assertions.assertEquals(2.0, ArithmeticOperations.divide(10, 5));
    }

    @Test
    void testDivisionByZero() {
        assertThrows(ArithmeticException.class, () -> ArithmeticOperations.divide(10, 0));
    }

    // Тесты для сравнения чисел
    @Test
    void testNumberComparison() {
        Assertions.assertEquals("5 больше 3", NumberComparator.compare(5, 3));
        Assertions.assertEquals("3 меньше 5", NumberComparator.compare(3, 5));
        Assertions.assertEquals("Числа равны", NumberComparator.compare(5, 5));
    }

    @Test
    void testComparisonMethods() {
        Assertions.assertTrue(NumberComparator.isFirstGreater(5, 3));
        Assertions.assertTrue(NumberComparator.isFirstLess(3, 5));
        Assertions.assertTrue(NumberComparator.isEqual(5, 5));
        Assertions.assertFalse(NumberComparator.isEqual(5, 3));
    }
}

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static org.testng.AssertJUnit.assertFalse;

public class CalculatorTests {

    // Тесты для факториала
    @Test
    public void testFactorial() {
        assertEquals(FactorialCalculator.factorial(0), 1);
        assertEquals(FactorialCalculator.factorial(1), 1);
        assertEquals(FactorialCalculator.factorial(2), 2);
        assertEquals(FactorialCalculator.factorial(3), 6);
        assertEquals(FactorialCalculator.factorial(4), 24);
        assertEquals(FactorialCalculator.factorial(5), 120);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testFactorialNegative() {
        FactorialCalculator.factorial(-1);
    }

    // Тесты для площади треугольника
    @Test
    public void testTriangleArea() {
        assertEquals(TriangleAreaCalculator.calculateArea(5, 4), 10.0);
        assertEquals(TriangleAreaCalculator.calculateArea(10, 5), 25.0);
    }

    @Test
    public void testTriangleAreaBySides() {
        assertEquals(TriangleAreaCalculator.calculateAreaBySides(3, 4, 5), 6.0, 0.001);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testTriangleAreaInvalidInput() {
        TriangleAreaCalculator.calculateArea(0, 5);
    }

    // Тесты для арифметических операций
    @Test
    public void testArithmeticOperations() {
        assertEquals(ArithmeticOperations.add(10, 5), 15);
        assertEquals(ArithmeticOperations.subtract(10, 5), 5);
        assertEquals(ArithmeticOperations.multiply(10, 5), 50);
        assertEquals(ArithmeticOperations.divide(10, 5), 2.0);
    }

    @Test(expectedExceptions = ArithmeticException.class)
    public void testDivisionByZero() {
        ArithmeticOperations.divide(10, 0);
    }

    // Тесты для сравнения чисел
    @Test
    public void testNumberComparison() {
        assertEquals(NumberComparator.compare(5, 3), "5 больше 3");
        assertEquals(NumberComparator.compare(3, 5), "3 меньше 5");
        assertEquals(NumberComparator.compare(5, 5), "Числа равны");
    }

    @Test
    public void testComparisonMethods() {
        assertTrue(NumberComparator.isFirstGreater(5, 3));
        assertTrue(NumberComparator.isFirstLess(3, 5));
        assertTrue(NumberComparator.isEqual(5, 5));
        assertFalse(NumberComparator.isEqual(5, 3));
    }
}

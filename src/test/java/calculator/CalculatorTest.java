package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Your tests for the Calculator class.
 * <p>
 * Write at least one test for every rule in the specification (the JavaDoc in Calculator.java).
 * Above every test, write a short comment explaining WHY you test this case.
 */
class CalculatorTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // Example "happy path" test: adding two positive numbers.
    @Test
    void addReturnsSumOfTwoPositiveNumbers() {
        assertEquals(5.0, calculator.add(2.0, 3.0), DELTA);
    }

    // Check that add works with negative numbers and with zero.
    @ParameterizedTest(name = "{0} + {1} = {2}")
    @CsvSource({
            "-2, -3, -5",
            "-2, 5, 3",
            "5, -2, 3",
            "7, 0, 7",
            "0, 7, 7",
            "0, 0, 0"
    })
    void addHandlesSignsAndZero(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), DELTA);
    }

    // Check that add works with decimal numbers, not only whole numbers.
    @Test
    void addWorksWithDecimals() {
        assertAll(
                () -> assertEquals(0.3, calculator.add(0.1, 0.2), DELTA),
                () -> assertEquals(4.0, calculator.add(1.5, 2.5), DELTA),
                () -> assertEquals(0.5, calculator.add(0.25, 0.25), DELTA)
        );
    }

    // Check that subtract does a - b and not b - a.
    // Also check negative numbers, zero and decimals.
    @ParameterizedTest(name = "{0} - {1} = {2}")
    @CsvSource({
            "5, 3, 2",
            "3, 5, -2",
            "-3, -5, 2",
            "-5, 3, -8",
            "0, 4, -4",
            "4, 0, 4",
            "2.5, 0.5, 2",
            "0.3, 0.1, 0.2"
    })
    void subtractReturnsAMinusB(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), DELTA);
    }

    // Check multiply with positive and negative numbers, zero, one and decimals.
    @ParameterizedTest(name = "{0} * {1} = {2}")
    @CsvSource({
            "3, 4, 12",
            "-3, 4, -12",
            "3, -4, -12",
            "-3, -4, 12",
            "5, 0, 0",
            "0, 5, 0",
            "7, 1, 7",
            "2.5, 4, 10",
            "0.5, 0.5, 0.25"
    })
    void multiplyReturnsProduct(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), DELTA);
    }

    // Check normal division. 7 / 2 must be 3.5, not 3.
    // Also check the order of the numbers, negative numbers and 0 / 5.
    @ParameterizedTest(name = "{0} / {1} = {2}")
    @CsvSource({
            "10, 2, 5",
            "7, 2, 3.5",
            "2, 8, 0.25",
            "1, 3, 0.3333333333333333",
            "-9, 3, -3",
            "9, -3, -3",
            "-9, -3, 3",
            "1, 0.5, 2",
            "0, 5, 0"
    })
    void divideReturnsQuotient(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), DELTA);
    }

    // We cannot divide by zero, so divide must throw IllegalArgumentException.
    @ParameterizedTest(name = "{0} / 0 throws")
    @ValueSource(doubles = {5, -5, 0.1})
    void divideByZeroThrowsIllegalArgument(double a) {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(a, 0));
    }

    // 0 / 0 also has no result, so divide must throw IllegalArgumentException.
    @Test
    void divideZeroByZeroThrowsIllegalArgument() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(0, 0));
    }

    // Check power with normal positive exponents.
    // A negative base gives a negative result for odd exponents and a positive result for even ones.
    @ParameterizedTest(name = "{0} ^ {1} = {2}")
    @CsvSource({
            "2, 3, 8",
            "2, 10, 1024",
            "1.5, 2, 2.25",
            "7, 1, 7",
            "-2, 3, -8",
            "-2, 2, 4",
            "0, 5, 0",
            "1, 100, 1"
    })
    void powerWithPositiveExponent(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    // Any number to the power 0 is 1.
    @ParameterizedTest(name = "{0} ^ 0 = 1")
    @ValueSource(doubles = {5, -3, 0.5})
    void powerWithZeroExponentIsOne(double base) {
        assertEquals(1.0, calculator.power(base, 0), DELTA);
    }

    // Check negative exponents, for example 2 ^ -2 = 1 / 4 = 0.25.
    @ParameterizedTest(name = "{0} ^ {1} = {2}")
    @CsvSource({
            "2, -2, 0.25",
            "10, -1, 0.1",
            "-2, -1, -0.5",
            "-2, -2, 0.25",
            "0.5, -3, 8"
    })
    void powerWithNegativeExponent(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    // 0 to a negative power means dividing by zero, so power must throw IllegalArgumentException.
    @ParameterizedTest(name = "0 ^ {0} throws")
    @ValueSource(ints = {-1, -2, -5})
    void powerZeroToNegativeExponentThrowsIllegalArgument(int exponent) {
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0, exponent));
    }

    // Check square roots of normal numbers, of 0 and 1, and of decimals.
    @ParameterizedTest(name = "sqrt({0}) = {1}")
    @CsvSource({
            "16, 4",
            "9, 3",
            "2, 1.4142135623730951",
            "0, 0",
            "1, 1",
            "0.25, 0.5",
            "2.25, 1.5"
    })
    void sqrtReturnsSquareRoot(double x, double expected) {
        assertEquals(expected, calculator.sqrt(x), DELTA);
    }

    // A negative number has no real square root, so sqrt must throw IllegalArgumentException.
    @ParameterizedTest(name = "sqrt({0}) throws")
    @ValueSource(doubles = {-4, -1, -0.25})
    void sqrtOfNegativeThrowsIllegalArgument(double x) {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(x));
    }

    // Check normal factorials. 0! is 1, not 0.
    // 20! is the biggest factorial that still fits in a long.
    @ParameterizedTest(name = "{0}! = {1}")
    @CsvSource({
            "0, 1",
            "1, 1",
            "2, 2",
            "5, 120",
            "10, 3628800",
            "20, 2432902008176640000"
    })
    void factorialReturnsProduct(int n, long expected) {
        assertEquals(expected, calculator.factorial(n));
    }

    // Factorial of a negative number does not exist, so factorial must throw IllegalArgumentException.
    @ParameterizedTest(name = "{0}! throws IllegalArgumentException")
    @ValueSource(ints = {-1, -5, Integer.MIN_VALUE})
    void factorialOfNegativeThrowsIllegalArgument(int n) {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(n));
    }

    // 21! and bigger do not fit in a long, so factorial must throw ArithmeticException.
    @ParameterizedTest(name = "{0}! throws ArithmeticException")
    @ValueSource(ints = {21, 25, 100})
    void factorialTooLargeForLongThrowsArithmetic(int n) {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(n));
    }
}

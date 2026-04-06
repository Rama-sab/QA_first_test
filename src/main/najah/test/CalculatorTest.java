package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.Timeout;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import main.najah.code.Calculator;
//import org.junit.jupiter.api.parallel.Execution;
//import org.junit.jupiter.api.parallel.ExecutionMode;
@DisplayName("Calculator Tests")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
//@Execution(ExecutionMode.CONCURRENT)
public class CalculatorTest {

    Calculator calc;

    @BeforeAll
    static void initAll() {
        System.out.println("BeforeAll Calculator tests starting ");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("AfterAll Calculator tests finished ");
    }

    @BeforeEach
    void setUp() throws Exception {
        calc = new Calculator();
        System.out.println("BeforeEach New Calculator instance created ");
    }

    @AfterEach
    void tearDown() {
        System.out.println("AfterEach Test finished ");
    }

    @Test
    @Order(1)
    @DisplayName("Add: sum of positive numbers returns correct result")
    void testAddValidPositiveNumbers() {
        int result = calc.add(2, 3, 5);
        assertEquals(10, result, "2 + 3 + 5 should equal 10");
        assertTrue(result > 0, "Sum of positive numbers must be positive");
    }

    @Test
    @Order(2)
    @DisplayName("Add: single argument returns itself")
    void testAddSingleArgument() {
        assertEquals(7, calc.add(7));
    }

    @Test
    @Order(3)
    @DisplayName("Add: no arguments returns zero")
    void testAddNoArguments() {
        assertEquals(0, calc.add());
    }

    @Test
    @Order(4)
    @DisplayName("Add: sum including negative numbers")
    void testAddWithNegativeNumbers() {
        int result = calc.add(-3, 3);
        assertEquals(0, result, "-3 + 3 should be 0");
    }

    @ParameterizedTest
    @Order(5)
    @DisplayName("Add (parameterized): various pairs produce correct sums")
    @CsvSource({
        "1, 2, 3",
        "0, 0, 0",
        "-1, 1, 0",
        "10, 20, 30"
    })
    void testAddParameterized(int a, int b, int expected) {
        assertEquals(expected, calc.add(a, b));
    }

    @Test
    @Order(6)
    @DisplayName("Divide: valid division returns correct quotient")
    void testDivideValid() {
        int result = calc.divide(10, 2);
        assertEquals(5, result, "10 / 2 should equal 5");
    }

    @Test
    @Order(7)
    @DisplayName("Divide: division by zero throws ArithmeticException")
    void testDivideByZero() {
        assertThrows(ArithmeticException.class, () -> calc.divide(10, 0),
                "Dividing by zero must throw ArithmeticException");
    }

    @Test
    @Order(8)
    @Timeout(value = 500, unit = TimeUnit.MILLISECONDS)
    @DisplayName("Divide: completes within 500 ms (timeout test)")
    void testDivideTimeout() {
        assertEquals(4, calc.divide(8, 2));
    }

    @Test
    @Order(9)
    @DisplayName("Factorial: 0! equals 1")
    void testFactorialZero() {
        assertEquals(1, calc.factorial(0));
    }

    @Test
    @Order(10)
    @DisplayName("Factorial: 5! equals 120")
    void testFactorialFive() {
        int result = calc.factorial(5);
        assertEquals(120, result, "5! should be 120");
        assertTrue(result > 0, "Factorial result must be positive");
    }

    @Test
    @Order(11)
    @DisplayName("Factorial: negative input throws IllegalArgumentException")
    void testFactorialNegativeInput() {
        assertThrows(IllegalArgumentException.class, () -> calc.factorial(-1),
                "Negative factorial input must throw IllegalArgumentException");
    }

    @ParameterizedTest
    @Order(12)
    @DisplayName("Factorial (parameterized): known values")
    @CsvSource({
        "0, 1",
        "1, 1",
        "3, 6",
        "4, 24"
    })
    void testFactorialParameterized(int input, int expected) {
        assertEquals(expected, calc.factorial(input));
    }
    @Test
    @Order(13)
    @Disabled("INTENTIONALLY FAILING ")
    @DisplayName("Disabled: intentionally wrong assertion")
    void testIntentionallyFailing() {
        
        assertEquals(99, calc.divide(10, 2), "This will always fail");
    }

}
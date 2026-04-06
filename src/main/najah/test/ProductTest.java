package main.najah.test;

import main.najah.code.Product;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;


@DisplayName("Product Test")
@Execution(value =ExecutionMode.CONCURRENT)
public class ProductTest {

    private Product product;

  

    @BeforeAll
    static void initAll() {
        System.out.println("BeforeAll Product tests starting ");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("AfterAll Product tests finished ");
    }

    @BeforeEach
    void setUp() throws Exception{
        product = new Product("Apple", 100.0);
        System.out.println("BeforeEach Product instance created ");
    }

    @AfterEach
    void tearDown() {
        System.out.println("AfterEach Product test finished ");
    }

    @Test
    @DisplayName("Constructor: valid product is created with correct name and price")
    void testConstructorValid() {
        assertEquals("Apple", product.getName(), "Name should be Apple");
        assertEquals(100.0, product.getPrice(), 0.001, "Price should be 100.0");
    }

    @Test
    @DisplayName("Constructor: negative price throws IllegalArgumentException")
    void testConstructorNegativePrice() {
        assertThrows(IllegalArgumentException.class,
                () -> new Product("Bad", -5.0),
                "Negative price must throw IllegalArgumentException");
    }

    @Test
    @DisplayName("Constructor: zero price is valid (boundary)")
    void testConstructorZeroPrice() {
        Product free = new Product("Free", 0.0);
        assertEquals(0.0, free.getPrice(), 0.001);
    }

    

    @Test
    @DisplayName("ApplyDiscount: valid 10% discount is stored correctly")
    void testApplyDiscountValid() {
        product.applyDiscount(10.0);
        assertEquals(10.0, product.getDiscount(), 0.001, "Discount should be 10%");
    }

    @Test
    @DisplayName("ApplyDiscount: discount above 50 throws IllegalArgumentException")
    void testApplyDiscountTooHigh() {
        assertThrows(IllegalArgumentException.class,
                () -> product.applyDiscount(51.0),
                "Discount > 50 must throw IllegalArgumentException");
    }

    @Test
    @DisplayName("ApplyDiscount: negative discount throws IllegalArgumentException")
    void testApplyDiscountNegative() {
        assertThrows(IllegalArgumentException.class,
                () -> product.applyDiscount(-1.0),
                "Negative discount must throw IllegalArgumentException");
    }



    

    @Test
    @DisplayName("GetFinalPrice: no discount returns original price")
    void testGetFinalPriceNoDiscount() {
        double finalPrice = product.getFinalPrice();
        assertEquals(100.0, finalPrice, 0.001, "No discount means full price");
        assertTrue(finalPrice > 0, "Final price must be positive");
    }

    @Test
    @DisplayName("GetFinalPrice: 20% discount gives 80.0 on a 100-priced product")
    void testGetFinalPriceWith20Discount() {
        product.applyDiscount(20.0);
        double finalPrice = product.getFinalPrice();
        assertEquals(80.0, finalPrice, 0.001, "100 - 20% = 80.0");
        assertNotEquals(100.0, finalPrice, "Final price must differ from original");
    }

    @ParameterizedTest
    @DisplayName("GetFinalPrice (parameterized): various discounts on 200-price product")
    @CsvSource({
        "0,   200.0",
        "10,  180.0",
        "25,  150.0",
        "50,  100.0"
    })
    void testGetFinalPriceParameterized(double discount, double expected) {
        Product p = new Product("Item", 200.0);
        p.applyDiscount(discount);
        assertEquals(expected, p.getFinalPrice(), 0.001);
    }

    

    @Test
    @Timeout(value = 500, unit = TimeUnit.MILLISECONDS)
    @DisplayName("GetFinalPrice: completes within 500 ms (timeout test)")
    void testGetFinalPriceTimeout() {
        product.applyDiscount(10.0);
        assertEquals(90.0, product.getFinalPrice(), 0.001);
    }

  

    @ParameterizedTest
    @DisplayName("Constructor (parameterized): products with different prices are valid")
    @ValueSource(doubles = {0.0, 1.0, 50.0, 999.99})
    void testConstructorVariousPrices(double price) {
        Product p = new Product("X", price);
        assertEquals(price, p.getPrice(), 0.001);
        assertNotNull(p.getName());
    }

    
    @Test
    @Disabled("INTENTIONALLY FAILING ")
    @DisplayName("Disabled: intentionally wrong price assertion")
    void testIntentionallyFailing() {
        
        assertEquals(999, product.getPrice(), "This will always fail ");
    }
}
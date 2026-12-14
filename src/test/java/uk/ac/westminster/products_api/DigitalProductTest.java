package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DigitalProductTest {

    private final DigitalProduct ebook =
            new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

    @Test
    void shouldApplyNormalDiscount() {
        ebook.applyDiscount(0.10);

        assertEquals(8.991, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldAcceptZeroDiscount() {
        ebook.applyDiscount(0);

        assertEquals(9.99, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldAcceptMaximumDiscount() {
        ebook.applyDiscount(0.20);

        assertEquals(7.992, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldRejectNegativeDiscount() {
        ebook.applyDiscount(0.10);

        assertThrows(
                IllegalArgumentException.class,
                () -> ebook.applyDiscount(-0.01)
        );

        assertEquals(8.991, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldRejectDiscountAboveTwentyPercent() {
        ebook.applyDiscount(0.10);

        assertThrows(
                IllegalArgumentException.class,
                () -> ebook.applyDiscount(0.21)
        );

        assertEquals(8.991, ebook.getDiscountedPrice(), 0.001);
    }
}

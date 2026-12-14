
package uk.ac.westminster.products_api.Repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.Product;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryProductRepositoryTest {

    private InMemoryProductRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryProductRepository();
    }

    @Test
    void shouldSaveNewProductAndAssignId() {
        Product product = new DigitalProduct(
                null, "Course notes", 4.99, "/dl/2", 1.1
        );

        Product saved = repository.save(product);

        assertNotNull(saved.getId());
        assertEquals("Course notes", saved.getName());
    }

    @Test
    void shouldReturnEmptyWhenProductDoesNotExist() {
        Optional<Product> result = repository.findById(999L);

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldDeleteProduct() {
        Product product = new DigitalProduct(
                null, "Test notes", 4.99, "/dl/3", 1.1
        );

        Product saved = repository.save(product);

        repository.delete(saved.getId());

        assertTrue(repository.findById(saved.getId()).isEmpty());
    }
}

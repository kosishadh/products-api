
package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import uk.ac.westminster.products_api.Repository.ProductRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    private final Product ebook =
            new DigitalProduct(1L, "E-book", 9.99, "/dl/1", 4.2);

    private final Product monitor =
            new PhysicalProduct(2L, "Monitor", 249.99, 5.4, "60x40");


    @Test
    void shouldReturnAllProducts() {

        when(repository.findAll()).thenReturn(List.of(ebook, monitor));

        List<Product> result = service.getAllProducts();

        assertEquals(2, result.size());
        assertEquals("E-book", result.get(0).getName());
    }


    @Test
    void shouldReturnProductById() {

        when(repository.findById(1L)).thenReturn(Optional.of(ebook));

        Optional<Product> result = service.getProductById(1L);

        assertTrue(result.isPresent());
        assertEquals("E-book", result.get().getName());
        assertEquals(9.99, result.get().getPrice(), 0.001);
    }


    @Test
    void shouldReturnEmptyWhenProductNotFound() {

        when(repository.findById(99L)).thenReturn(Optional.empty());

        Optional<Product> result = service.getProductById(99L);

        assertTrue(result.isEmpty());
    }


    @Test
    void shouldSaveNewProduct() {

        Product notes =
                new DigitalProduct(null, "Course notes", 4.99, "/dl/2", 1.1);

        when(repository.save(notes)).thenReturn(notes);

        Product result = service.addProduct(notes);

        verify(repository).save(notes);
        assertEquals("Course notes", result.getName());
    }


    @Test
    void shouldDeleteProduct() {

        service.deleteProduct(1L);

        verify(repository).delete(1L);
    }

    @Test
    void shouldFindProductsByName() {

        when(repository.findAll()).thenReturn(List.of(ebook, monitor));

        List<Product> result = service.findByName("E-book");

        assertEquals(1, result.size());
        assertEquals("E-book", result.get(0).getName());
    }

    @Test
    void shouldReturnAllSummaries() {

        when(repository.findAll()).thenReturn(List.of(ebook, monitor));

        List<String> result = service.getAllSummaries();

        assertEquals(2, result.size());
        assertTrue(result.get(0).contains("E-book"));
        assertTrue(result.get(1).contains("Monitor"));
    }
}

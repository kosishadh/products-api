
package uk.ac.westminster.products_api.Repository;

import org.springframework.context.annotation.Primary;
import uk.ac.westminster.products_api.Product;
import uk.ac.westminster.products_api.PhysicalProduct;
import uk.ac.westminster.products_api.DigitalProduct;

import org.springframework.stereotype.Repository;

import org.springframework.context.annotation.Primary;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

@Primary
@Repository
public class InMemoryProductRepository implements ProductRepository {

    private final Map<Long, Product> store = new HashMap<>();

    private Long nextId = 1L;

    public InMemoryProductRepository() {

        save(new PhysicalProduct(
                null, "Laptop", 1200.0, 2.5, "35x25x2 cm"));

        save(new PhysicalProduct(
                null, "Keyboard", 50.0, 0.8, "45x15x3 cm"));

        save(new DigitalProduct(
                null, "Java Course", 30.0,
                "https://example.com/java", 500.0));
    }

    @Override
    public Product save(Product product) {

        if (product.getId() == null) {
            product.setId(nextId);
            nextId++;
        }

        store.put(product.getId(), product);

        return product;
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public void delete(Long id) {
        store.remove(id);
    }
}

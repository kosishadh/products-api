
package uk.ac.westminster.products_api;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import io.swagger.v3.oas.annotations.Operation;

@RestController
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @Operation(
            summary = "Get all products",
            description = "Returns a list of all available products."
    )
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @Operation(
            summary = "Get a product by ID",
            description = "Returns a product using its ID. Returns null if the product does not exist."
    )
    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @Operation(
            summary = "Create a new product",
            description = "Creates and saves a new product and returns the created product."
    )
    @PostMapping("/products")
    public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }

    @Operation(
            summary = "Delete a product by ID",
            description = "Deletes a product using its ID."
    )
    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

    @Operation(
            summary = "Search products by name",
            description = "Returns a list of products matching the provided name."
    )
    @GetMapping("/products/search")
    public List<Product> search(@RequestParam String name) {
        return productService.findByName(name);
    }

    @Operation(
            summary = "Get all product summaries",
            description = "Returns a list containing summaries of all available products."
    )
    @GetMapping("/products/summaries")
    public List<String> getSummaries() {
        return productService.getAllSummaries();
    }
}

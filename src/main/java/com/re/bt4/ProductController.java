package com.re.bt4;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final Map<String, Product> products = new LinkedHashMap<>();

    public ProductController() {
        products.put("P001", new Product("P001", "Keyboard", 450000, 10));
        products.put("P002", new Product("P002", "Mouse", 250000, 20));
    }

    @GetMapping
    public List<Product> getProducts() {
        return List.copyOf(products.values());
    }

    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        products.put(product.productId(), product);
        return product;
    }

    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(@PathVariable String productId, @RequestBody ProductRequest request) {
        if (!products.containsKey(productId)) {
            return ResponseEntity.status(404)
                    .body(new MessageResponse("Product with id " + productId + " does not exist"));
        }

        Product updatedProduct = new Product(productId, request.name(), request.price(), request.quantity());
        products.put(productId, updatedProduct);
        return ResponseEntity.ok(updatedProduct);
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<MessageResponse> deleteProduct(@PathVariable String productId) {
        if (!products.containsKey(productId)) {
            return ResponseEntity.status(404)
                    .body(new MessageResponse("Product with id " + productId + " does not exist"));
        }

        products.remove(productId);
        return ResponseEntity.ok(new MessageResponse("Deleted product with id " + productId + " successfully"));
    }

    public record Product(String productId, String name, double price, int quantity) {
    }

    public record ProductRequest(String name, double price, int quantity) {
    }

    public record MessageResponse(String message) {
    }
}

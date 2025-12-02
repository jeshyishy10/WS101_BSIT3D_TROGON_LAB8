package com.Trogon.Lab8.demo;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class ProductService {
    private final List<Product> products = new ArrayList<>();
    private final AtomicInteger productCount = new AtomicInteger(0);

    public ProductService() {
        // Initialize with sample data
        products.add(new Product(productCount.incrementAndGet(), "paper", 20.00F));
        products.add(new Product(productCount.incrementAndGet(), "pencil", 11.50F));
        products.add(new Product(productCount.incrementAndGet(), "eraser", 25.99F));
    }

    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }

    public Product getProductById(String id) {
        Integer productId = parseId(id);
        return products.stream()
                .filter(product -> product.id().equals(productId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Product with id " + id + " not found"));
    }

    public Product addProduct(String name, Float price) {
        if (name == null || name.trim().isEmpty()) {
            throw new RuntimeException("Product name cannot be empty");
        }
        if (price == null || price <= 0) {
            throw new RuntimeException("Product price must be positive");
        }

        Product product = new Product(productCount.incrementAndGet(), name.trim(), price);
        products.add(product);
        return product;
    }

    public String deleteProductById(String id) {
        Integer productId = parseId(id);

        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).id().equals(productId)) {
                products.remove(i);
                return "Product with id " + id + " deleted successfully";
            }
        }
        throw new RuntimeException("Product with id " + id + " not found");
    }

    public Product updateProductById(String id, String name, Float price) {
        Integer productId = parseId(id);

        for (int i = 0; i < products.size(); i++) {
            Product current = products.get(i);
            if (current.id().equals(productId)) {
                // Update only provided fields
                String updatedName = (name != null && !name.trim().isEmpty()) ? name.trim() : current.name();
                Float updatedPrice = (price != null && price > 0) ? price : current.price();

                Product updatedProduct = new Product(productId, updatedName, updatedPrice);
                products.set(i, updatedProduct);
                return updatedProduct;
            }
        }
        throw new RuntimeException("Product with id " + id + " not found");
    }

    private Integer parseId(String id) {
        try {
            return Integer.parseInt(id);
        } catch (NumberFormatException e) {
            throw new RuntimeException("Invalid product ID: " + id);
        }
    }
}
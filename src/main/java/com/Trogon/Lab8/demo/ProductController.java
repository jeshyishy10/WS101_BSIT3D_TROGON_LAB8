package com.Trogon.Lab8.demo;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @QueryMapping
    public List<Product> products() {
        return productService.getProducts();
    }

    @QueryMapping
    public Product productById(@Argument String id) {
        return productService.getProductById(id);
    }

    @MutationMapping
    public Product addProduct(@Argument String name, @Argument Float price) {
        return productService.addProduct(name, price);
    }

    @MutationMapping
    public String deleteProductById(@Argument String id) {
        return productService.deleteProductById(id);
    }

    @MutationMapping
    public Product updateProductById(@Argument String id,
                                     @Argument String name,
                                     @Argument Float price) {
        return productService.updateProductById(id, name, price);
    }
}
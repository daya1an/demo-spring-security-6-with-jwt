package com.demo.security.spring_security_6.controller;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    public record Product(Integer id, String name, Double price) { }

    List<Product> products = new ArrayList<>(List.of(
            new Product(1, "Laptop", 800.00),
            new Product(2, "Smartphone", 500.00),
            new Product(3, "Tablet", 300.00)
    ));

    @GetMapping
    public List<Product> getAllProducts() {
        return products;
    }

    @PostMapping
    public Product addProduct( @RequestBody Product newProduct) {
        System.out.println("Added Product: " + newProduct);
        products.add(newProduct);
        return newProduct;
    }

    @GetMapping("/csrf")
    public CsrfToken getToken(HttpServletRequest request) {
        return (CsrfToken) request.getAttribute("_csrf");
    }
}

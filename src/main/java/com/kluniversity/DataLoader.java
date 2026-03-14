package com.kluniversity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        productRepository.save(new Product("iPhone 15", "Electronics", 75000.0));
        productRepository.save(new Product("Samsung TV", "Electronics", 45000.0));
        productRepository.save(new Product("Nike Shoes", "Footwear", 5000.0));
        productRepository.save(new Product("Adidas Shoes", "Footwear", 4500.0));
        productRepository.save(new Product("Dell Laptop", "Electronics", 65000.0));
        productRepository.save(new Product("Cotton Shirt", "Clothing", 1500.0));
        productRepository.save(new Product("Jeans", "Clothing", 2500.0));
        productRepository.save(new Product("Sony Headphones", "Electronics", 8000.0));

        System.out.println("Sample data loaded successfully!");
    }
}
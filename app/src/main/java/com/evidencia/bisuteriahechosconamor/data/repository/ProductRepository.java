package com.evidencia.bisuteriahechosconamor.data.repository;

import com.evidencia.bisuteriahechosconamor.data.model.Product;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository {
    private static ProductRepository instance;
    private final List<Product> products = new ArrayList<>();

    private ProductRepository() {
        // Mock data from JSON
        products.add(new Product("1", "Collar de perlas", "Perla", "Collares", 45000.0, 10, 5));
        products.add(new Product("2", "Aretes de plata", "Plata", "Aretes", 25000.0, 15, 5));
        products.add(new Product("3", "Pulsera de cristales", "Cristal", "Pulseras", 18000.0, 20, 5));
        products.add(new Product("4", "Dijes para collar", "Metal", "Dijes", 8000.0, 3, 5));
        products.add(new Product("5", "Tobillera dorada", "Acero dorado", "Tobilleras", 22000.0, 8, 5));
    }

    public static synchronized ProductRepository getInstance() {
        if (instance == null) {
            instance = new ProductRepository();
        }
        return instance;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void updateProduct(Product product) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(product.getId())) {
                products.set(i, product);
                break;
            }
        }
    }

    public void deleteProduct(String productId) {
        products.removeIf(p -> p.getId().equals(productId));
    }
    
    public void updateStock(String productId, int quantity) {
        for (Product p : products) {
            if (p.getId().equals(productId)) {
                p.setStock(p.getStock() + quantity);
                break;
            }
        }
    }
}

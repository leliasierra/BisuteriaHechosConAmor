package com.evidencia.bisuteriahechosconamor.data.repository;

import com.evidencia.bisuteriahechosconamor.data.local.PrefsManager;
import com.evidencia.bisuteriahechosconamor.data.model.Product;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository {
    private static ProductRepository instance;
    private final List<Product> products;
    private final PrefsManager prefsManager;

    private ProductRepository(Context context) {
        prefsManager = new PrefsManager(context);
        products = prefsManager.getProducts();
        
        if (products.isEmpty()) {
            // Mock data from JSON if empty
            products.add(new Product("1", "Collar de perlas", "Perla", "Collares", 45000.0, 10, 5));
            products.add(new Product("2", "Aretes de plata", "Plata", "Aretes", 25000.0, 15, 5));
            products.add(new Product("3", "Pulsera de cristales", "Cristal", "Pulseras", 18000.0, 20, 5));
            products.add(new Product("4", "Dijes para collar", "Metal", "Dijes", 8000.0, 3, 5));
            products.add(new Product("5", "Tobillera dorada", "Acero dorado", "Tobilleras", 22000.0, 8, 5));
            prefsManager.saveProducts(products);
        }
    }

    public static synchronized ProductRepository getInstance(Context context) {
        if (instance == null) {
            instance = new ProductRepository(context);
        }
        return instance;
    }

    public List<Product> getProducts() {
        return products;
    }

    public List<String> getCategories() {
        List<String> categories = new ArrayList<>();
        for (Product p : products) {
            if (!categories.contains(p.getCategory())) {
                categories.add(p.getCategory());
            }
        }
        return categories;
    }

    public List<String> getMaterials() {
        List<String> materials = new ArrayList<>();
        for (Product p : products) {
            if (!materials.contains(p.getMaterial())) {
                materials.add(p.getMaterial());
            }
        }
        return materials;
    }

    public void addProduct(Product product) {
        products.add(product);
        prefsManager.saveProducts(products);
    }

    public void updateProduct(Product product) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(product.getId())) {
                products.set(i, product);
                break;
            }
        }
        prefsManager.saveProducts(products);
    }

    public void deleteProduct(String productId) {
        products.removeIf(p -> p.getId().equals(productId));
        prefsManager.saveProducts(products);
    }
    
    public void updateStock(String productId, int quantity) {
        for (Product p : products) {
            if (p.getId().equals(productId)) {
                p.setStock(p.getStock() + quantity);
                break;
            }
        }
        prefsManager.saveProducts(products);
    }
}

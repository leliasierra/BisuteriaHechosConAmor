package com.evidencia.bisuteriahechosconamor.data.repository;

import com.evidencia.bisuteriahechosconamor.data.model.Sale;
import java.util.ArrayList;
import java.util.List;

public class SaleRepository {
    private static SaleRepository instance;
    private final List<Sale> sales = new ArrayList<>();

    private SaleRepository() {
        // Mock data from JSON
        sales.add(new Sale("1", "1", "Collar de perlas", 2, 45000.0));
        sales.add(new Sale("2", "2", "Aretes de plata", 1, 25000.0));
        sales.add(new Sale("3", "3", "Pulsera de cristales", 3, 18000.0));
    }

    public static synchronized SaleRepository getInstance() {
        if (instance == null) {
            instance = new SaleRepository();
        }
        return instance;
    }

    public List<Sale> getSales() {
        return sales;
    }

    public void addSale(Sale sale) {
        sales.add(sale);
    }
}

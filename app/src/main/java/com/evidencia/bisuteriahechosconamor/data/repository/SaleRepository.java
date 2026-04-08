package com.evidencia.bisuteriahechosconamor.data.repository;

import com.evidencia.bisuteriahechosconamor.data.local.PrefsManager;
import com.evidencia.bisuteriahechosconamor.data.model.Sale;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;

public class SaleRepository {
    private static SaleRepository instance;
    private final List<Sale> sales;
    private final PrefsManager prefsManager;

    private SaleRepository(Context context) {
        prefsManager = new PrefsManager(context);
        sales = prefsManager.getSales();
        
        if (sales.isEmpty()) {
            // Mock data from JSON
            sales.add(new Sale("1", "1", "Collar de perlas", 2, 45000.0));
            sales.add(new Sale("2", "2", "Aretes de plata", 1, 25000.0));
            sales.add(new Sale("3", "3", "Pulsera de cristales", 3, 18000.0));
            prefsManager.saveSales(sales);
        }
    }

    public static synchronized SaleRepository getInstance(Context context) {
        if (instance == null) {
            instance = new SaleRepository(context);
        }
        return instance;
    }

    public List<Sale> getSales() {
        return sales;
    }

    public void addSale(Sale sale) {
        sales.add(sale);
        prefsManager.saveSales(sales);
    }
}

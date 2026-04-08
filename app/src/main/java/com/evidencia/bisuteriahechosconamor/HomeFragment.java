package com.evidencia.bisuteriahechosconamor;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.evidencia.bisuteriahechosconamor.data.model.Sale;
import com.evidencia.bisuteriahechosconamor.data.repository.ProductRepository;
import com.evidencia.bisuteriahechosconamor.data.repository.SaleRepository;
import java.util.Locale;

public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        
        TextView tvTotalProducts = view.findViewById(R.id.tvTotalProducts);
        TextView tvTotalSales = view.findViewById(R.id.tvTotalSales);
        
        // Obtener datos de los repositorios
        int totalProducts = ProductRepository.getInstance(getContext()).getProducts().size();
        double totalSalesAmount = 0;
        for (Sale sale : SaleRepository.getInstance(getContext()).getSales()) {
            totalSalesAmount += sale.getTotal();
        }
        
        tvTotalProducts.setText(String.valueOf(totalProducts));
        tvTotalSales.setText(String.format(Locale.getDefault(), "$%,.2f", totalSalesAmount));
        
        return view;
    }
}

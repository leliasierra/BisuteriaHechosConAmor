package com.evidencia.bisuteriahechosconamor;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.evidencia.bisuteriahechosconamor.data.model.Product;
import com.evidencia.bisuteriahechosconamor.data.model.Sale;
import com.evidencia.bisuteriahechosconamor.data.repository.ProductRepository;
import com.evidencia.bisuteriahechosconamor.data.repository.SaleRepository;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

public class SalesFragment extends Fragment {

    private RecyclerView rvSales;
    private SaleAdapter adapter;
    private SaleRepository saleRepository;
    private ProductRepository productRepository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_sales, container, false);

        saleRepository = SaleRepository.getInstance(getContext());
        productRepository = ProductRepository.getInstance(getContext());
        rvSales = view.findViewById(R.id.rvSales);
        View btnAdd = view.findViewById(R.id.btnNewSale);

        setupRecyclerView();

        btnAdd.setOnClickListener(v -> showSaleDialog());

        return view;
    }

    private void setupRecyclerView() {
        adapter = new SaleAdapter(saleRepository.getSales());
        rvSales.setLayoutManager(new LinearLayoutManager(getContext()));
        rvSales.setAdapter(adapter);
    }

    private void showSaleDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        View view = LayoutInflater.from(getContext()).inflate(R.layout.dialog_sale, null);

        Spinner spinnerProducts = view.findViewById(R.id.spinnerProducts);
        EditText etQuantity = view.findViewById(R.id.etSaleQuantity);
        TextView tvTotal = view.findViewById(R.id.tvSaleTotal);

        List<Product> products = productRepository.getProducts();
        ArrayAdapter<Product> spinnerAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_dropdown_item, products);
        spinnerProducts.setAdapter(spinnerAdapter);

        etQuantity.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                calculateTotal(spinnerProducts, etQuantity, tvTotal);
            }
        });

        builder.setView(view)
                .setPositiveButton("Registrar Venta", (dialog, which) -> {
                    Product selectedProduct = (Product) spinnerProducts.getSelectedItem();
                    String qtyStr = etQuantity.getText().toString();
                    
                    if (selectedProduct != null && !qtyStr.isEmpty()) {
                        int quantity = Integer.parseInt(qtyStr);
                        if (selectedProduct.getStock() >= quantity) {
                            Sale sale = new Sale(UUID.randomUUID().toString(), selectedProduct.getId(), selectedProduct.getName(), quantity, selectedProduct.getPrice());
                            saleRepository.addSale(sale);
                            
                            // Actualizar stock del producto
                            selectedProduct.setStock(selectedProduct.getStock() - quantity);
                            
                            adapter.notifyDataSetChanged();
                            Toast.makeText(getContext(), "Venta exitosa", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(getContext(), "Stock insuficiente", Toast.LENGTH_SHORT).show();
                        }
                    }
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void calculateTotal(Spinner spinner, EditText etQty, TextView tvTotal) {
        Product p = (Product) spinner.getSelectedItem();
        String qtyStr = etQty.getText().toString();
        if (p != null && !qtyStr.isEmpty()) {
            double total = p.getPrice() * Integer.parseInt(qtyStr);
            tvTotal.setText(String.format(Locale.getDefault(), "Total: $%,.2f", total));
        } else {
            tvTotal.setText("Total: $0.00");
        }
    }
}

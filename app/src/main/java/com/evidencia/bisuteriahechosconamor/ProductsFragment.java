package com.evidencia.bisuteriahechosconamor;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.evidencia.bisuteriahechosconamor.data.model.Product;
import com.evidencia.bisuteriahechosconamor.data.repository.ProductRepository;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;
import java.util.UUID;

public class ProductsFragment extends Fragment {

    private RecyclerView rvProducts;
    private ProductAdapter adapter;
    private ProductRepository repository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_products, container, false);

        repository = ProductRepository.getInstance(getContext());
        rvProducts = view.findViewById(R.id.rvProducts);
        FloatingActionButton fabAdd = view.findViewById(R.id.fabAddProduct);

        setupRecyclerView();

        fabAdd.setOnClickListener(v -> showProductDialog(null));

        return view;
    }

    private void setupRecyclerView() {
        adapter = new ProductAdapter(repository.getProducts(), new ProductAdapter.OnProductClickListener() {
            @Override
            public void onEditClick(Product product) {
                showProductDialog(product);
            }

            @Override
            public void onDeleteClick(Product product) {
                showDeleteConfirmation(product);
            }
        });
        rvProducts.setLayoutManager(new LinearLayoutManager(getContext()));
        rvProducts.setAdapter(adapter);
    }

    private void showDeleteConfirmation(Product product) {
        new AlertDialog.Builder(getContext())
                .setTitle("Eliminar Producto")
                .setMessage("¿Estás seguro de que deseas eliminar " + product.getName() + "?")
                .setPositiveButton("Eliminar", (dialog, which) -> {
                    repository.deleteProduct(product.getId());
                    adapter.notifyDataSetChanged();
                    Toast.makeText(getContext(), "Producto eliminado", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void showProductDialog(@Nullable Product productToEdit) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        View view = LayoutInflater.from(getContext()).inflate(R.layout.dialog_product, null);
        
        EditText etName = view.findViewById(R.id.etProductName);
        AutoCompleteTextView etMaterial = view.findViewById(R.id.etProductMaterial);
        AutoCompleteTextView etCategory = view.findViewById(R.id.etProductCategory);
        EditText etPrice = view.findViewById(R.id.etProductPrice);
        EditText etStock = view.findViewById(R.id.etProductStock);
        EditText etMinStock = view.findViewById(R.id.etProductMinStock);

        // Setup AutoCompleteTextViews
        ArrayAdapter<String> materialAdapter = new ArrayAdapter<>(getContext(),
                android.R.layout.simple_dropdown_item_1line, repository.getMaterials());
        etMaterial.setAdapter(materialAdapter);

        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(getContext(),
                android.R.layout.simple_dropdown_item_1line, repository.getCategories());
        etCategory.setAdapter(categoryAdapter);

        if (productToEdit != null) {
            etName.setText(productToEdit.getName());
            etMaterial.setText(productToEdit.getMaterial());
            etCategory.setText(productToEdit.getCategory());
            etPrice.setText(String.valueOf(productToEdit.getPrice()));
            etStock.setText(String.valueOf(productToEdit.getStock()));
            etMinStock.setText(String.valueOf(productToEdit.getMinStock()));
        }

        builder.setView(view)
                .setPositiveButton("Guardar", (dialog, which) -> {
                    String name = etName.getText().toString();
                    String material = etMaterial.getText().toString();
                    String category = etCategory.getText().toString();
                    double price = Double.parseDouble(etPrice.getText().toString().isEmpty() ? "0" : etPrice.getText().toString());
                    int stock = Integer.parseInt(etStock.getText().toString().isEmpty() ? "0" : etStock.getText().toString());
                    int minStock = Integer.parseInt(etMinStock.getText().toString().isEmpty() ? "0" : etMinStock.getText().toString());

                    if (productToEdit == null) {
                        Product newProduct = new Product(UUID.randomUUID().toString(), name, material, category, price, stock, minStock);
                        repository.addProduct(newProduct);
                    } else {
                        productToEdit.setName(name);
                        productToEdit.setMaterial(material);
                        productToEdit.setCategory(category);
                        productToEdit.setPrice(price);
                        productToEdit.setStock(stock);
                        productToEdit.setMinStock(minStock);
                        repository.updateProduct(productToEdit);
                    }
                    adapter.notifyDataSetChanged();
                    Toast.makeText(getContext(), "Producto guardado", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }
}

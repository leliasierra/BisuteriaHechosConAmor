package com.evidencia.bisuteriahechosconamor;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.evidencia.bisuteriahechosconamor.data.model.Product;
import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private List<Product> productList;
    private OnProductClickListener listener;

    public interface OnProductClickListener {
        void onEditClick(Product product);
        void onDeleteClick(Product product);
    }

    public ProductAdapter(List<Product> productList, OnProductClickListener listener) {
        this.productList = productList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = productList.get(position);
        holder.tvProductName.setText(product.getName());
        holder.tvProductMaterial.setText(product.getMaterial());
        holder.tvProductCategory.setText(product.getCategory());
        holder.tvProductPrice.setText(String.format("$%.2f", product.getPrice()));
        holder.tvProductStock.setText("Stock: " + product.getStock());
        
        if (product.getStock() <= product.getMinStock()) {
            holder.tvProductStock.setTextColor(android.graphics.Color.RED);
        } else {
            holder.tvProductStock.setTextColor(android.graphics.Color.parseColor("#E91E63"));
        }

        holder.itemView.setOnClickListener(v -> listener.onEditClick(product));
        holder.itemView.setOnLongClickListener(v -> {
            listener.onDeleteClick(product);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    static class ProductViewHolder extends RecyclerView.ViewHolder {
        TextView tvProductName, tvProductMaterial, tvProductCategory, tvProductPrice, tvProductStock;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            tvProductName = itemView.findViewById(R.id.tvProductName);
            tvProductMaterial = itemView.findViewById(R.id.tvProductMaterial);
            tvProductCategory = itemView.findViewById(R.id.tvProductCategory);
            tvProductPrice = itemView.findViewById(R.id.tvProductPrice);
            tvProductStock = itemView.findViewById(R.id.tvProductStock);
        }
    }
}

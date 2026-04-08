package com.evidencia.bisuteriahechosconamor;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.evidencia.bisuteriahechosconamor.data.model.Sale;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class SaleAdapter extends RecyclerView.Adapter<SaleAdapter.SaleViewHolder> {

    private List<Sale> saleList;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());

    public SaleAdapter(List<Sale> saleList) {
        this.saleList = saleList;
    }

    @NonNull
    @Override
    public SaleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_sale, parent, false);
        return new SaleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SaleViewHolder holder, int position) {
        Sale sale = saleList.get(position);
        holder.tvProductName.setText(sale.getProductName());
        holder.tvQuantity.setText("Cantidad: " + sale.getQuantity());
        holder.tvDate.setText(dateFormat.format(sale.getDate()));
        holder.tvTotal.setText(String.format(Locale.getDefault(), "$%,.2f", sale.getTotal()));
    }

    @Override
    public int getItemCount() {
        return saleList.size();
    }

    static class SaleViewHolder extends RecyclerView.ViewHolder {
        TextView tvProductName, tvQuantity, tvDate, tvTotal;

        public SaleViewHolder(@NonNull View itemView) {
            super(itemView);
            tvProductName = itemView.findViewById(R.id.tvSaleProductName);
            tvQuantity = itemView.findViewById(R.id.tvSaleQuantity);
            tvDate = itemView.findViewById(R.id.tvSaleDate);
            tvTotal = itemView.findViewById(R.id.tvSaleTotal);
        }
    }
}

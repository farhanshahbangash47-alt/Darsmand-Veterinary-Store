package com.example.drsamandveternierystore.adapter;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.PopupMenu;
import androidx.recyclerview.widget.RecyclerView;

import com.example.drsamandveternierystore.R;
import com.example.drsamandveternierystore.model.Product;

import java.util.List;
import java.util.Locale;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    public interface OnProductActionListener {
        void onProductClick(Product product);
        void onEditProduct(Product product);
        void onDeleteProduct(Product product);
        void onViewDetails(Product product);
    }

    private List<Product> productList;
    private final OnProductActionListener listener;
    private Product contextSelectedProduct;

    public ProductAdapter(List<Product> productList, OnProductActionListener listener) {
        this.productList = productList;
        this.listener = listener;
    }

    public void updateList(List<Product> newList) {
        this.productList = newList;
        notifyDataSetChanged();
    }

    public Product getContextSelectedProduct() {
        return contextSelectedProduct;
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
        holder.txtProductName.setText(product.getName());
        holder.txtProductCode.setText(String.format("Code: %s", product.getCode()));
        holder.txtSalePrice.setText(String.format(Locale.US, "$%.2f", product.getSalePrice()));
        holder.txtPurchasePrice.setText(String.format(Locale.US, "$%.2f", product.getPurchasePrice()));
        holder.txtStockBadge.setText(product.getBatchNo());
        holder.txtExpiryDate.setText(product.getExpiryDate());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onProductClick(product);
        });

        holder.itemView.setOnLongClickListener(v -> {
            contextSelectedProduct = product;
            v.showContextMenu();
            return true;
        });

        if (holder.btnMoreOptions != null) {
            holder.btnMoreOptions.setOnClickListener(v -> {
                PopupMenu popup = new PopupMenu(v.getContext(), v);
                popup.inflate(R.menu.menu_popup_product);
                popup.setOnMenuItemClickListener(item -> {
                    int itemId = item.getItemId();
                    if (itemId == R.id.popup_details) {
                        if (listener != null) listener.onViewDetails(product);
                        return true;
                    } else if (itemId == R.id.popup_edit) {
                        if (listener != null) listener.onEditProduct(product);
                        return true;
                    } else if (itemId == R.id.popup_delete) {
                        if (listener != null) listener.onDeleteProduct(product);
                        return true;
                    }
                    return false;
                });
                popup.show();
            });
        }
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    public static class ProductViewHolder extends RecyclerView.ViewHolder implements View.OnCreateContextMenuListener {
        TextView txtProductName, txtProductCode, txtSalePrice, txtPurchasePrice, txtStockBadge, txtExpiryDate;
        ImageButton btnMoreOptions;

        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            txtProductName = itemView.findViewById(R.id.txtProductName);
            txtProductCode = itemView.findViewById(R.id.txtProductCode);
            txtSalePrice = itemView.findViewById(R.id.txtSalePrice);
            txtPurchasePrice = itemView.findViewById(R.id.txtPurchasePrice);
            txtStockBadge = itemView.findViewById(R.id.txtStockBadge);
            txtExpiryDate = itemView.findViewById(R.id.txtExpiryDate);
            btnMoreOptions = itemView.findViewById(R.id.btnMoreOptions);

            itemView.setOnCreateContextMenuListener(this);
        }

        @Override
        public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
            menu.setHeaderTitle("Product Options");
            menu.add(ContextMenu.NONE, R.id.context_view_details, 1, "View Details");
            menu.add(ContextMenu.NONE, R.id.context_edit_product, 2, "Edit Product");
            menu.add(ContextMenu.NONE, R.id.context_delete_product, 3, "Delete Product");
        }
    }
}

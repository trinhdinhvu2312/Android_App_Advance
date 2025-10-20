package com.example.cuahangtienloi.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.example.cuahangtienloi.R;
import com.example.cuahangtienloi.model.Product;

/**
 * Optimized RecyclerView adapter using ListAdapter and DiffUtil for better performance
 */
public class ProductAdapter extends ListAdapter<Product, ProductAdapter.ProductViewHolder> {
    
    private OnProductClickListener listener;
    
    public interface OnProductClickListener {
        void onProductClick(Product product);
    }
    
    public ProductAdapter() {
        super(DIFF_CALLBACK);
    }
    
    public void setOnProductClickListener(OnProductClickListener listener) {
        this.listener = listener;
    }
    
    // DiffUtil callback for efficient list updates
    private static final DiffUtil.ItemCallback<Product> DIFF_CALLBACK = new DiffUtil.ItemCallback<Product>() {
        @Override
        public boolean areItemsTheSame(@NonNull Product oldItem, @NonNull Product newItem) {
            return oldItem.getId() == newItem.getId();
        }
        
        @Override
        public boolean areContentsTheSame(@NonNull Product oldItem, @NonNull Product newItem) {
            return oldItem.equals(newItem);
        }
    };
    
    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product, parent, false);
        return new ProductViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = getItem(position);
        holder.bind(product);
    }
    
    class ProductViewHolder extends RecyclerView.ViewHolder {
        private final ImageView imageProduct;
        private final TextView textProductName;
        private final TextView textProductDescription;
        private final TextView textPrice;
        
        public ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            
            // Cache view references for better performance
            imageProduct = itemView.findViewById(R.id.imageProduct);
            textProductName = itemView.findViewById(R.id.textProductName);
            textProductDescription = itemView.findViewById(R.id.textProductDescription);
            textPrice = itemView.findViewById(R.id.textPrice);
            
            // Set click listener
            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onProductClick(getItem(position));
                }
            });
        }
        
        public void bind(Product product) {
            textProductName.setText(product.getName());
            textProductDescription.setText(product.getDescription());
            textPrice.setText(String.format("$%.2f", product.getPrice()));
            
            // Load image efficiently (placeholder for now)
            // In a real app, use Glide or Picasso for image loading:
            // Glide.with(itemView.getContext())
            //     .load(product.getImageUrl())
            //     .placeholder(R.drawable.placeholder)
            //     .into(imageProduct);
            
            imageProduct.setImageResource(R.drawable.ic_launcher_foreground);
        }
    }
}
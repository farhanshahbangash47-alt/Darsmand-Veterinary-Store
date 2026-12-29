package com.example.drsamandveternierystore.data;

import android.content.Context;

import com.example.drsamandveternierystore.model.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductRepository {
    private static ProductRepository instance;
    private DatabaseHelper dbHelper;

    private ProductRepository() {}

    public static synchronized ProductRepository getInstance(Context context) {
        if (instance == null) {
            instance = new ProductRepository();
            if (context != null) {
                instance.dbHelper = new DatabaseHelper(context.getApplicationContext());
            }
        }
        return instance;
    }

    public static synchronized ProductRepository getInstance() {
        return getInstance(null);
    }

    public List<Product> getAllProducts() {
        if (dbHelper != null) {
            return dbHelper.getAllProducts();
        }
        return new ArrayList<>();
    }

    public List<Product> getProductsByCategory(String category) {
        List<Product> all = getAllProducts();
        if (category == null || category.equalsIgnoreCase("All") || category.equalsIgnoreCase("All Products") || category.equalsIgnoreCase("All Medicines")) {
            return all;
        }
        List<Product> filtered = new ArrayList<>();
        for (Product product : all) {
            if (product.getCategory().equalsIgnoreCase(category)) {
                filtered.add(product);
            }
        }
        return filtered;
    }

    public void addProduct(Product product) {
        if (dbHelper != null) {
            dbHelper.addProduct(product);
        }
    }

    public void updateProduct(Product product) {
        if (dbHelper != null) {
            dbHelper.updateProduct(product);
        }
    }

    public void deleteProduct(int id) {
        if (dbHelper != null) {
            dbHelper.deleteProduct(id);
        }
    }
}

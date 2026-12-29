package com.example.drsamandveternierystore.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.drsamandveternierystore.model.Product;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "darsmand_vet.db";
    private static final int DATABASE_VERSION = 1;

    // Table Products
    private static final String TABLE_PRODUCTS = "products";
    private static final String COL_ID = "id";
    private static final String COL_NAME = "name";
    private static final String COL_CODE = "code";
    private static final String COL_CATEGORY = "category";
    private static final String COL_PURCHASE_PRICE = "purchase_price";
    private static final String COL_SALE_PRICE = "sale_price";
    private static final String COL_STOCK = "stock";
    private static final String COL_BATCH_NO = "batch_no";
    private static final String COL_SUPPLIER = "supplier";
    private static final String COL_EXPIRY_DATE = "expiry_date";
    private static final String COL_STATUS = "status";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_PRODUCTS_TABLE = "CREATE TABLE " + TABLE_PRODUCTS + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_NAME + " TEXT, "
                + COL_CODE + " TEXT, "
                + COL_CATEGORY + " TEXT, "
                + COL_PURCHASE_PRICE + " REAL, "
                + COL_SALE_PRICE + " REAL, "
                + COL_STOCK + " INTEGER, "
                + COL_BATCH_NO + " TEXT, "
                + COL_SUPPLIER + " TEXT, "
                + COL_EXPIRY_DATE + " TEXT, "
                + COL_STATUS + " TEXT" + ")";
        db.execSQL(CREATE_PRODUCTS_TABLE);

        // Populate initial default data
        insertInitialData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRODUCTS);
        onCreate(db);
    }

    private void insertInitialData(SQLiteDatabase db) {
        insertProductWithDb(db, new Product(0, "Napa 500 mg", "52641", "Medicines", 0.80, 1.00, 100, "1 Box, 100 pcs", "Square Pharma", "24 Jan 2024", "In Stock"));
        insertProductWithDb(db, new Product(0, "Paracetamol 500mg", "PO-1-20260410-1", "Medicines", 10.00, 13.00, 100, "PO-1-20260410-1", "Medpharma", "10-04-2028", "In Stock"));
        insertProductWithDb(db, new Product(0, "Amoxicillin Vet 500mg", "VET-500", "Medicines", 12.00, 15.50, 120, "120 pcs", "VetPharma", "15-08-2027", "In Stock"));
        insertProductWithDb(db, new Product(0, "Canine Rabies Vaccine", "VAC-09", "Vaccines", 20.00, 25.00, 85, "VAC-09", "GlobalVet", "10-04-2026", "Expiring Soon"));
        insertProductWithDb(db, new Product(0, "Multivitamin Pet Syrup", "SUP-12", "Supplements", 9.00, 12.99, 150, "SUP-12", "PetHealth", "20-12-2028", "In Stock"));
        insertProductWithDb(db, new Product(0, "Anti-Flea & Tick Spray", "ACC-88", "Accessories", 14.00, 18.75, 95, "ACC-88", "PetCare", "18-05-2027", "In Stock"));
    }

    private void insertProductWithDb(SQLiteDatabase db, Product product) {
        ContentValues values = new ContentValues();
        values.put(COL_NAME, product.getName());
        values.put(COL_CODE, product.getCode());
        values.put(COL_CATEGORY, product.getCategory());
        values.put(COL_PURCHASE_PRICE, product.getPurchasePrice());
        values.put(COL_SALE_PRICE, product.getSalePrice());
        values.put(COL_STOCK, product.getStock());
        values.put(COL_BATCH_NO, product.getBatchNo());
        values.put(COL_SUPPLIER, product.getSupplier());
        values.put(COL_EXPIRY_DATE, product.getExpiryDate());
        values.put(COL_STATUS, product.getStatus());
        db.insert(TABLE_PRODUCTS, null, values);
    }

    public void addProduct(Product product) {
        SQLiteDatabase db = this.getWritableDatabase();
        insertProductWithDb(db, product);
    }

    public List<Product> getAllProducts() {
        List<Product> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_PRODUCTS, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COL_NAME));
                String code = cursor.getString(cursor.getColumnIndexOrThrow(COL_CODE));
                String category = cursor.getString(cursor.getColumnIndexOrThrow(COL_CATEGORY));
                double purchasePrice = cursor.getDouble(cursor.getColumnIndexOrThrow(COL_PURCHASE_PRICE));
                double salePrice = cursor.getDouble(cursor.getColumnIndexOrThrow(COL_SALE_PRICE));
                int stock = cursor.getInt(cursor.getColumnIndexOrThrow(COL_STOCK));
                String batchNo = cursor.getString(cursor.getColumnIndexOrThrow(COL_BATCH_NO));
                String supplier = cursor.getString(cursor.getColumnIndexOrThrow(COL_SUPPLIER));
                String expiryDate = cursor.getString(cursor.getColumnIndexOrThrow(COL_EXPIRY_DATE));
                String status = cursor.getString(cursor.getColumnIndexOrThrow(COL_STATUS));

                list.add(new Product(id, name, code, category, purchasePrice, salePrice, stock, batchNo, supplier, expiryDate, status));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public void updateProduct(Product product) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NAME, product.getName());
        values.put(COL_CATEGORY, product.getCategory());
        values.put(COL_SALE_PRICE, product.getSalePrice());
        values.put(COL_STOCK, product.getStock());

        db.update(TABLE_PRODUCTS, values, COL_ID + " = ?", new String[]{String.valueOf(product.getId())});
    }

    public void deleteProduct(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_PRODUCTS, COL_ID + " = ?", new String[]{String.valueOf(id)});
    }
}

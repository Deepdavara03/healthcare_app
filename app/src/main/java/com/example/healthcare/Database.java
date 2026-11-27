package com.example.healthcare;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.healthcare.model.CartItem;
import com.example.healthcare.model.OrderModel;
import com.example.healthcare.util.PasswordUtils;

import java.util.ArrayList;

public class Database extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "healthcare.db";
    private static final int DATABASE_VERSION = 2;

    public Database(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createUsers = "CREATE TABLE users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT UNIQUE, " +
                "email TEXT, " +
                "password TEXT, " +
                "role TEXT DEFAULT 'patient')";
        db.execSQL(createUsers);

        String createCart = "CREATE TABLE cart (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT, " +
                "product TEXT, " +
                "price REAL, " +
                "quantity INTEGER DEFAULT 1, " +
                "otype TEXT)";
        db.execSQL(createCart);

        String createOrderPlace = "CREATE TABLE orderplace (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT, " +
                "fullname TEXT, " +
                "address TEXT, " +
                "contactno TEXT, " +
                "pincode INTEGER, " +
                "date TEXT, " +
                "time TEXT, " +
                "amount REAL, " +
                "otype TEXT, " +
                "status TEXT DEFAULT 'CONFIRMED')";
        db.execSQL(createOrderPlace);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            // Safe upgrade without crashing existing tables
            db.execSQL("DROP TABLE IF EXISTS users");
            db.execSQL("DROP TABLE IF EXISTS cart");
            db.execSQL("DROP TABLE IF EXISTS orderplace");
            onCreate(db);
        }
    }

    // ==================== AUTHENTICATION ====================

    public void register(String username, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("username", username);
        cv.put("email", email);
        cv.put("password", PasswordUtils.hashPassword(password));
        cv.put("role", "patient");
        db.insertWithOnConflict("users", null, cv, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public int login(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        String hashedPassword = PasswordUtils.hashPassword(password);

        // Check hashed password
        Cursor c = db.rawQuery("SELECT * FROM users WHERE username=? AND password=?", new String[]{username, hashedPassword});
        if (c.moveToFirst()) {
            c.close();
            return 1;
        }
        c.close();

        // Fallback for legacy unhashed entries (backward compatibility)
        Cursor legacyCursor = db.rawQuery("SELECT * FROM users WHERE username=? AND password=?", new String[]{username, password});
        if (legacyCursor.moveToFirst()) {
            legacyCursor.close();
            // Automatically upgrade password to hash
            ContentValues cv = new ContentValues();
            cv.put("password", hashedPassword);
            db.update("users", cv, "username=?", new String[]{username});
            return 1;
        }
        legacyCursor.close();
        return 0;
    }

    // ==================== CART MANAGEMENT ====================

    public void addCart(String username, String product, float price, String otype) {
        SQLiteDatabase db = this.getWritableDatabase();

        // Check if item already in cart; if yes, increment quantity
        Cursor c = db.rawQuery("SELECT id, quantity FROM cart WHERE username=? AND product=? AND otype=?",
                new String[]{username, product, otype});

        if (c.moveToFirst()) {
            int id = c.getInt(0);
            int currentQty = c.getInt(1);
            c.close();

            ContentValues cv = new ContentValues();
            cv.put("quantity", currentQty + 1);
            db.update("cart", cv, "id=?", new String[]{String.valueOf(id)});
        } else {
            c.close();
            ContentValues cv = new ContentValues();
            cv.put("username", username);
            cv.put("product", product);
            cv.put("price", price);
            cv.put("quantity", 1);
            cv.put("otype", otype);
            db.insert("cart", null, cv);
        }
    }

    public int checkCart(String username, String product) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM cart WHERE username=? AND product=?", new String[]{username, product});
        int result = c.moveToFirst() ? 1 : 0;
        c.close();
        return result;
    }

    public void updateCartQuantity(int cartId, int newQuantity) {
        SQLiteDatabase db = this.getWritableDatabase();
        if (newQuantity <= 0) {
            deleteCartItem(cartId);
        } else {
            ContentValues cv = new ContentValues();
            cv.put("quantity", newQuantity);
            db.update("cart", cv, "id=?", new String[]{String.valueOf(cartId)});
        }
    }

    public void deleteCartItem(int cartId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("cart", "id=?", new String[]{String.valueOf(cartId)});
    }

    public void removeCart(String username, String otype) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("cart", "username=? AND otype=?", new String[]{username, otype});
    }

    public ArrayList<CartItem> getCartItems(String username, String otype) {
        ArrayList<CartItem> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id, username, product, price, quantity, otype FROM cart WHERE username=? AND otype=?",
                new String[]{username, otype});

        if (c.moveToFirst()) {
            do {
                int id = c.getInt(0);
                String user = c.getString(1);
                String product = c.getString(2);
                float price = c.getFloat(3);
                int qty = c.getInt(4);
                String type = c.getString(5);
                list.add(new CartItem(id, user, product, price, qty > 0 ? qty : 1, type));
            } while (c.moveToNext());
        }
        c.close();
        return list;
    }

    // Legacy method maintained for backward compatibility
    public ArrayList<String> getCartData(String username, String otype) {
        ArrayList<String> arr = new ArrayList<>();
        ArrayList<CartItem> items = getCartItems(username, otype);
        for (CartItem item : items) {
            arr.add(item.getProduct() + "$" + item.getPrice());
        }
        return arr;
    }

    // ==================== ORDER & APPOINTMENT MANAGEMENT ====================

    public void addOrder(String username, String fullname, String address, String contact, int pincode, String date, String time, float price, String otype) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("username", username);
        cv.put("fullname", fullname);
        cv.put("address", address);
        cv.put("contactno", contact);
        cv.put("pincode", pincode);
        cv.put("date", date);
        cv.put("time", time);
        cv.put("amount", price);
        cv.put("otype", otype);
        cv.put("status", "CONFIRMED");
        db.insert("orderplace", null, cv);
    }

    public ArrayList<OrderModel> getOrders(String username) {
        ArrayList<OrderModel> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id, username, fullname, address, contactno, pincode, date, time, amount, otype, status FROM orderplace WHERE username=? ORDER BY id DESC",
                new String[]{username});

        if (c.moveToFirst()) {
            do {
                int id = c.getInt(0);
                String user = c.getString(1);
                String fullname = c.getString(2);
                String address = c.getString(3);
                String contact = c.getString(4);
                int pincode = c.getInt(5);
                String date = c.getString(6);
                String time = c.getString(7);
                float amount = c.getFloat(8);
                String otype = c.getString(9);
                String status = c.getString(10);
                list.add(new OrderModel(id, user, fullname, address, contact, pincode, date, time, amount, otype, status));
            } while (c.moveToNext());
        }
        c.close();
        return list;
    }

    public ArrayList<OrderModel> getAllOrders() {
        ArrayList<OrderModel> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id, username, fullname, address, contactno, pincode, date, time, amount, otype, status FROM orderplace ORDER BY id DESC", null);

        if (c.moveToFirst()) {
            do {
                int id = c.getInt(0);
                String user = c.getString(1);
                String fullname = c.getString(2);
                String address = c.getString(3);
                String contact = c.getString(4);
                int pincode = c.getInt(5);
                String date = c.getString(6);
                String time = c.getString(7);
                float amount = c.getFloat(8);
                String otype = c.getString(9);
                String status = c.getString(10);
                list.add(new OrderModel(id, user, fullname, address, contact, pincode, date, time, amount, otype, status));
            } while (c.moveToNext());
        }
        c.close();
        return list;
    }

    public boolean cancelOrder(int orderId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("status", "CANCELLED");
        int rows = db.update("orderplace", cv, "id=?", new String[]{String.valueOf(orderId)});
        return rows > 0;
    }

    // Legacy method maintained for backward compatibility
    public ArrayList<String> getOrderData(String username) {
        ArrayList<String> arr = new ArrayList<>();
        ArrayList<OrderModel> orders = getOrders(username);
        for (OrderModel o : orders) {
            arr.add(o.getFullname() + "$" +
                    o.getAddress() + "$" +
                    o.getContactno() + "$" +
                    o.getPincode() + "$" +
                    o.getDate() + "$" +
                    o.getTime() + "$" +
                    o.getAmount() + "$" +
                    o.getOtype());
        }
        return arr;
    }

    public int checkAppointmentExists(String username, String fullname, String address, String contact, String date, String time) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM orderplace WHERE username=? AND fullname=? AND address=? AND contactno=? AND date=? AND time=? AND status != 'CANCELLED'",
                new String[]{username, fullname, address, contact, date, time});
        int result = c.moveToFirst() ? 1 : 0;
        c.close();
        return result;
    }
}

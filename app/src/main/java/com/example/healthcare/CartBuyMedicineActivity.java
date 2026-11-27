package com.example.healthcare;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.healthcare.adapter.CartAdapter;
import com.example.healthcare.model.CartItem;

import java.util.ArrayList;
import java.util.Calendar;

public class CartBuyMedicineActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CartAdapter adapter;
    private ArrayList<CartItem> cartList;
    private TextView tvTotal;
    private DatePickerDialog datePickerDialog;
    private Button dateButton, btnCheckout, btnBack;
    private Database db;
    private String username;
    private float total = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart_buy_medicine);

        dateButton = findViewById(R.id.buttonBMCartDate);
        btnCheckout = findViewById(R.id.buttonBMCartCheckout);
        btnBack = findViewById(R.id.buttonBMCartBack);
        tvTotal = findViewById(R.id.textViewBMCartTotalCost);
        recyclerView = findViewById(R.id.recyclerViewBMCart);

        SharedPreferences sharedpreferences = getSharedPreferences("shared_prefs", Context.MODE_PRIVATE);
        username = sharedpreferences.getString("username", "");

        db = new Database(getApplicationContext());
        loadCartData();

        adapter = new CartAdapter(cartList, new CartAdapter.CartItemListener() {
            @Override
            public void onQuantityChanged(CartItem item, int newQuantity) {
                db.updateCartQuantity(item.getId(), newQuantity);
                recalculateTotal();
            }

            @Override
            public void onItemDeleted(CartItem item) {
                db.deleteCartItem(item.getId());
                loadCartData();
                adapter.updateData(cartList);
                Toast.makeText(getApplicationContext(), "Medicine removed from cart", Toast.LENGTH_SHORT).show();
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnBack.setOnClickListener(view -> finish());

        btnCheckout.setOnClickListener(view -> {
            if (cartList == null || cartList.isEmpty()) {
                Toast.makeText(getApplicationContext(), "Cart is empty", Toast.LENGTH_SHORT).show();
                return;
            }
            String dateStr = dateButton.getText().toString();
            if (dateStr.equals("Select Delivery Date")) {
                Toast.makeText(getApplicationContext(), "Please select delivery date", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent it = new Intent(CartBuyMedicineActivity.this, BuyMedicineBookActivity.class);
            it.putExtra("price", String.valueOf((int) total));
            it.putExtra("date", dateStr);
            startActivity(it);
            finish();
        });

        initDatePicker();
        dateButton.setOnClickListener(view -> datePickerDialog.show());
    }

    private void loadCartData() {
        cartList = db.getCartItems(username, "medicine");
        recalculateTotal();
    }

    private void recalculateTotal() {
        total = 0;
        if (cartList != null) {
            for (CartItem item : cartList) {
                total += item.getTotalItemPrice();
            }
        }
        tvTotal.setText("Total Cost : ₹ " + (int) total + "/-");
    }

    private void initDatePicker() {
        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);
        int day = cal.get(Calendar.DAY_OF_MONTH);

        datePickerDialog = new DatePickerDialog(this, (view, y, m, d) -> {
            dateButton.setText(d + "/" + (m + 1) + "/" + y);
        }, year, month, day);

        datePickerDialog.getDatePicker().setMinDate(cal.getTimeInMillis() + 86400000);
    }
}

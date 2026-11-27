package com.example.healthcare;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import com.example.healthcare.adapter.OrderAdapter;
import com.example.healthcare.model.OrderModel;

import java.util.ArrayList;

public class OrderDetailsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private OrderAdapter adapter;
    private ArrayList<OrderModel> orderList;
    private Button btnBack;
    private Database db;
    private String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_details);

        btnBack = findViewById(R.id.buttonODBack);
        recyclerView = findViewById(R.id.recyclerViewOD);

        btnBack.setOnClickListener(view -> finish());

        db = new Database(getApplicationContext());
        SharedPreferences sharedpreferences = getSharedPreferences("shared_prefs", Context.MODE_PRIVATE);
        username = sharedpreferences.getString("username", "");

        loadOrders();

        adapter = new OrderAdapter(orderList, order -> {
            new AlertDialog.Builder(OrderDetailsActivity.this)
                    .setTitle("Cancel " + order.getOtype().toUpperCase())
                    .setMessage("Are you sure you want to cancel this booking/order?")
                    .setPositiveButton("Yes, Cancel", (dialog, which) -> {
                        boolean cancelled = db.cancelOrder(order.getId());
                        if (cancelled) {
                            Toast.makeText(getApplicationContext(), "Cancelled successfully", Toast.LENGTH_SHORT).show();
                            loadOrders();
                            adapter.updateList(orderList);
                        } else {
                            Toast.makeText(getApplicationContext(), "Failed to cancel", Toast.LENGTH_SHORT).show();
                        }
                    })
                    .setNegativeButton("No", null)
                    .show();
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    private void loadOrders() {
        orderList = db.getOrders(username);
    }
}

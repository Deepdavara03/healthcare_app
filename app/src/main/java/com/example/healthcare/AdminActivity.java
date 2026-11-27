package com.example.healthcare;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.healthcare.adapter.OrderAdapter;
import com.example.healthcare.model.OrderModel;

import java.util.ArrayList;

public class AdminActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private OrderAdapter adapter;
    private ArrayList<OrderModel> allOrders;
    private ArrayList<OrderModel> filteredOrders;
    private Database db;

    private TextView tvTotal, tvAppointments, tvMedicines;
    private Button btnAll, btnAppointments, btnLab, btnMedicine, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        tvTotal = findViewById(R.id.tvTotalCount);
        tvAppointments = findViewById(R.id.tvAppointmentCount);
        tvMedicines = findViewById(R.id.tvMedicineCount);

        btnAll = findViewById(R.id.btnFilterAll);
        btnAppointments = findViewById(R.id.btnFilterAppointments);
        btnLab = findViewById(R.id.btnFilterLab);
        btnMedicine = findViewById(R.id.btnFilterMedicine);
        btnBack = findViewById(R.id.buttonAdminBack);
        recyclerView = findViewById(R.id.recyclerViewAdmin);

        db = new Database(getApplicationContext());
        loadData();

        adapter = new OrderAdapter(filteredOrders, order -> {
            new AlertDialog.Builder(AdminActivity.this)
                    .setTitle("Admin: Cancel " + order.getOtype().toUpperCase())
                    .setMessage("Are you sure you want to cancel booking #" + order.getId() + " for " + order.getFullname() + "?")
                    .setPositiveButton("Yes, Cancel", (dialog, which) -> {
                        boolean cancelled = db.cancelOrder(order.getId());
                        if (cancelled) {
                            Toast.makeText(getApplicationContext(), "Booking #" + order.getId() + " cancelled", Toast.LENGTH_SHORT).show();
                            loadData();
                        }
                    })
                    .setNegativeButton("No", null)
                    .show();
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnAll.setOnClickListener(v -> filterList("ALL"));
        btnAppointments.setOnClickListener(v -> filterList("appointment"));
        btnLab.setOnClickListener(v -> filterList("lab"));
        btnMedicine.setOnClickListener(v -> filterList("medicine"));

        btnBack.setOnClickListener(v -> finish());
    }

    private void loadData() {
        allOrders = db.getAllOrders();
        filteredOrders = new ArrayList<>(allOrders);

        int totalCount = allOrders.size();
        int appCount = 0;
        int medCount = 0;

        for (OrderModel o : allOrders) {
            if ("appointment".equalsIgnoreCase(o.getOtype())) {
                appCount++;
            } else if ("medicine".equalsIgnoreCase(o.getOtype())) {
                medCount++;
            }
        }

        tvTotal.setText(String.valueOf(totalCount));
        tvAppointments.setText(String.valueOf(appCount));
        tvMedicines.setText(String.valueOf(medCount));

        if (adapter != null) {
            adapter.updateList(filteredOrders);
        }
    }

    private void filterList(String type) {
        filteredOrders = new ArrayList<>();
        if ("ALL".equalsIgnoreCase(type)) {
            filteredOrders.addAll(allOrders);
        } else {
            for (OrderModel o : allOrders) {
                if (type.equalsIgnoreCase(o.getOtype())) {
                    filteredOrders.add(o);
                }
            }
        }
        adapter.updateList(filteredOrders);
    }
}

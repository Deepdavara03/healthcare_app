package com.example.healthcare;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import com.example.healthcare.adapter.LabTestAdapter;
import com.example.healthcare.model.LabTestModel;

import java.util.ArrayList;

public class LabTestActivity extends AppCompatActivity {

    private String[][] packages = {
            {"Package 1 : Full Body Checkup", "999"},
            {"Package 2 : Blood Glucose Fasting", "299"},
            {"Package 3 : COVID-19 Antibody - IgG", "899"},
            {"Package 4 : Thyroid Profile", "499"},
            {"Package 5 : Immunity Check", "699"}
    };

    private String[] package_details = {
            "Blood Glucose Fasting\nComplete Hemogram\nHbA1c\nIron Studies\nLipid Profile\nLiver Function Test\nKidney Function Test",
            "Blood Glucose Fasting\nAssesses blood glucose level after overnight fast",
            "COVID-19 Antibody - IgG\nDetects IgG antibodies to indicate prior exposure or vaccination",
            "Thyroid Profile-Total\nTriiodothyronine (T3)\nThyroxine (T4)\nTSH Ultra-sensitive",
            "Complete Hemogram\nCRP (C Reactive Protein) Quantitative, Serum\nIron Studies\nKidney Function Test\nVitamin D Total-25 Hydroxy\nLiver Function Test\nLipid Profile"
    };

    private RecyclerView recyclerView;
    private LabTestAdapter adapter;
    private ArrayList<LabTestModel> testList;
    private Button btnGoToCart, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab_test);

        btnGoToCart = findViewById(R.id.buttonLTGoToCart);
        btnBack = findViewById(R.id.buttonLTBack);
        recyclerView = findViewById(R.id.recyclerViewLT);

        testList = new ArrayList<>();
        for (int i = 0; i < packages.length; i++) {
            testList.add(new LabTestModel(packages[i][0], package_details[i], Float.parseFloat(packages[i][1])));
        }

        adapter = new LabTestAdapter(testList, test -> {
            Intent it = new Intent(LabTestActivity.this, LabTestDetailsActivity.class);
            it.putExtra("text1", test.getName());
            it.putExtra("text2", test.getDetails());
            it.putExtra("text3", String.valueOf((int) test.getPrice()));
            startActivity(it);
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnBack.setOnClickListener(view -> finish());

        btnGoToCart.setOnClickListener(view -> startActivity(new Intent(LabTestActivity.this, CartLabActivity.class)));
    }
}

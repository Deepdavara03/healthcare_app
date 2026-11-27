package com.example.healthcare;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;

import com.example.healthcare.adapter.MedicineAdapter;
import com.example.healthcare.model.MedicineModel;

import java.util.ArrayList;

public class BuyMedicineActivity extends AppCompatActivity {

    private String[][] packages = {
            {"Uprise-D3 60K Capsule", "Building and keeping the bones & teeth strong\nReducing Fatigue/stress and muscular pains\nBoosting immunity and increasing resistance against infection", "50"},
            {"HealthVit Chromium Picolinate 200mcg Capsule", "Provides relief from vitamin B deficiencies\nHelps in formation of red blood cells\nMaintains healthy nervous system", "305"},
            {"Vitamin B Complex Capsules", "Promotes overall health as well as skin benefits\nHelps reduce skin blemish and pigmentation\nSafeguards the skin from harsh UVA and UVB rays", "448"},
            {"Inlife Vitamin E Wheat Germ Oil Capsule", "Helps reduce the risk of cardiovascular diseases\nProtects and keeps cells healthy\nProvides natural antioxidant defense", "539"},
            {"Dolo 650 Tablet", "Dolo 650 Tablet helps relieve pain and fever by blocking the release of certain chemical messengers responsible for fever and pain.", "30"},
            {"Crocin 650 Advance Tablet", "Fast relief from headache, body ache, fever, and mild arthritis pain.", "50"},
            {"Strepsils Medicated Lozenges for Sore Throat", "Relieves symptoms of bacterial throat infection\nProvides a warm and comforting feeling during sore throat", "40"},
            {"Tata 1mg Calcium + Vitamin D3", "Reduces the risk of calcium deficiency and osteoporosis\nPromotes mobility and flexibility of joints", "130"},
            {"Feronia -XT Tablet", "Helps manage iron deficiency due to chronic blood loss or low dietary iron intake", "180"}
    };

    private RecyclerView recyclerView;
    private MedicineAdapter adapter;
    private ArrayList<MedicineModel> medicineList;
    private EditText edSearch;
    private Button btnBack, btnGoToCart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_buy_medicine);

        recyclerView = findViewById(R.id.recyclerViewBM);
        btnBack = findViewById(R.id.buttonBMBack);
        btnGoToCart = findViewById(R.id.buttonBMGoToCart);
        edSearch = findViewById(R.id.edSearchMedicine);

        medicineList = new ArrayList<>();
        for (String[] med : packages) {
            medicineList.add(new MedicineModel(med[0], med[1], Float.parseFloat(med[2])));
        }

        adapter = new MedicineAdapter(medicineList, medicine -> {
            Intent it = new Intent(BuyMedicineActivity.this, BuyMedicineDetailsActivity.class);
            it.putExtra("text1", medicine.getName());
            it.putExtra("text2", medicine.getDetails());
            it.putExtra("text3", String.valueOf((int) medicine.getPrice()));
            startActivity(it);
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        edSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.getFilter().filter(s);
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });

        btnBack.setOnClickListener(view -> finish());

        btnGoToCart.setOnClickListener(view -> startActivity(new Intent(BuyMedicineActivity.this, CartBuyMedicineActivity.class)));
    }
}

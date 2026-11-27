package com.example.healthcare;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.example.healthcare.adapter.DoctorAdapter;
import com.example.healthcare.model.DoctorModel;

import java.util.ArrayList;

public class DoctorDetailsActivity extends AppCompatActivity {

    private String[][] doctor_details1 = {
            {"Dr. Ajit Saste", "Hospital Address : Pimpri", "Exp : 5yrs", "Mobile No : 9898989898", "600"},
            {"Dr. Prasad Pawar", "Hospital Address : Nigdi", "Exp : 15yrs", "Mobile No : 7898989898", "900"},
            {"Dr. Swapnil Kale", "Hospital Address : Pune", "Exp : 8yrs", "Mobile No : 8898989898", "300"},
            {"Dr. Deepak Deshmukh", "Hospital Address : Chinchwad", "Exp : 6yrs", "Mobile No : 9898000000", "500"},
            {"Dr. Ashok Panda", "Hospital Address : Katraj", "Exp : 7yrs", "Mobile No : 7798989898", "800"}
    };

    private String[][] doctor_details2 = {
            {"Dr. Neelam Patil", "Hospital Address : Camp", "Exp : 4yrs", "Mobile No : 9898012345", "400"},
            {"Dr. Swati Pawar", "Hospital Address : Shivaji Nagar", "Exp : 12yrs", "Mobile No : 7898012345", "600"},
            {"Dr. Neeraja Kale", "Hospital Address : Baner", "Exp : 5yrs", "Mobile No : 8898012345", "500"},
            {"Dr. Mayuri Joshi", "Hospital Address : Kothrud", "Exp : 9yrs", "Mobile No : 9898012346", "700"},
            {"Dr. Minakshi Sharma", "Hospital Address : Hinjewadi", "Exp : 3yrs", "Mobile No : 7798012345", "450"}
    };

    private String[][] doctor_details3 = {
            {"Dr. Seema Patil", "Hospital Address : Aundh", "Exp : 4yrs", "Mobile No : 9898123456", "300"},
            {"Dr. Pankaj Parab", "Hospital Address : Nigdi", "Exp : 7yrs", "Mobile No : 7898123456", "500"},
            {"Dr. Monish Jain", "Hospital Address : Deccan", "Exp : 13yrs", "Mobile No : 8898123456", "700"},
            {"Dr. Vishal Deshmukh", "Hospital Address : Kothrud", "Exp : 6yrs", "Mobile No : 9898123457", "400"},
            {"Dr. Shrikant Borse", "Hospital Address : Hadapsar", "Exp : 10yrs", "Mobile No : 7798123456", "600"}
    };

    private String[][] doctor_details4 = {
            {"Dr. Amol Gawade", "Hospital Address : Pune Station", "Exp : 14yrs", "Mobile No : 9898234567", "1000"},
            {"Dr. Prasad Mule", "Hospital Address : Swargate", "Exp : 18yrs", "Mobile No : 7898234567", "1200"},
            {"Dr. Nilesh Borate", "Hospital Address : Pimpri", "Exp : 8yrs", "Mobile No : 8898234567", "900"},
            {"Dr. Deepak Patil", "Hospital Address : Wakad", "Exp : 11yrs", "Mobile No : 9898234568", "1100"},
            {"Dr. Amit Shah", "Hospital Address : Viman Nagar", "Exp : 6yrs", "Mobile No : 7798234567", "800"}
    };

    private String[][] doctor_details5 = {
            {"Dr. Saurabh Kadam", "Hospital Address : Shivajinagar", "Exp : 15yrs", "Mobile No : 9898345678", "1500"},
            {"Dr. Mukesh Sharma", "Hospital Address : Kalyani Nagar", "Exp : 10yrs", "Mobile No : 7898345678", "1200"},
            {"Dr. Rakesh Kothari", "Hospital Address : Kothrud", "Exp : 20yrs", "Mobile No : 8898345678", "1800"},
            {"Dr. Sandeep Kulkarni", "Hospital Address : Camp", "Exp : 12yrs", "Mobile No : 9898345679", "1400"},
            {"Dr. Jayant Pawar", "Hospital Address : Nigdi", "Exp : 9yrs", "Mobile No : 7798345678", "1000"}
    };

    private TextView tvTitle;
    private Button btnBack;
    private EditText edSearch;
    private RecyclerView recyclerView;
    private DoctorAdapter adapter;
    private ArrayList<DoctorModel> doctorList;
    private ArrayList<DoctorModel> currentFilteredList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_details);

        tvTitle = findViewById(R.id.textViewDDTitle);
        btnBack = findViewById(R.id.buttonDDBack);
        edSearch = findViewById(R.id.edSearchDoctor);
        recyclerView = findViewById(R.id.recyclerViewDD);

        Intent it = getIntent();
        String title = it.getStringExtra("title");
        if (title == null) title = "Family Physicians";
        tvTitle.setText(title);

        String[][] rawDoctors;
        if (title.equals("Family Physicians")) rawDoctors = doctor_details1;
        else if (title.equals("Dietician")) rawDoctors = doctor_details2;
        else if (title.equals("Dentist")) rawDoctors = doctor_details3;
        else if (title.equals("Surgeon")) rawDoctors = doctor_details4;
        else rawDoctors = doctor_details5;

        doctorList = new ArrayList<>();
        for (String[] doc : rawDoctors) {
            doctorList.add(new DoctorModel(doc[0], doc[1], doc[2], doc[3], doc[4], title));
        }
        currentFilteredList = new ArrayList<>(doctorList);

        final String currentTitle = title;
        adapter = new DoctorAdapter(currentFilteredList, new DoctorAdapter.OnDoctorClickListener() {
            @Override
            public void onDoctorClick(DoctorModel doctor) {
                Intent bookIntent = new Intent(DoctorDetailsActivity.this, BookAppointmentActivity.class);
                bookIntent.putExtra("text1", currentTitle);
                bookIntent.putExtra("text2", doctor.getName());
                bookIntent.putExtra("text3", doctor.getAddress());
                bookIntent.putExtra("text4", doctor.getMobile());
                bookIntent.putExtra("text5", doctor.getFees());
                startActivity(bookIntent);
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Search filtering
        edSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterDoctors(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });

        btnBack.setOnClickListener(v -> finish());
    }

    private void filterDoctors(String query) {
        String cleanQuery = query == null ? "" : query.toLowerCase().trim();
        ArrayList<DoctorModel> filtered = new ArrayList<>();
        if (cleanQuery.isEmpty()) {
            filtered.addAll(doctorList);
        } else {
            for (DoctorModel doc : doctorList) {
                if (doc.getName().toLowerCase().contains(cleanQuery) ||
                        doc.getAddress().toLowerCase().contains(cleanQuery)) {
                    filtered.add(doc);
                }
            }
        }
        currentFilteredList = filtered;
        adapter.updateList(currentFilteredList);
    }
}

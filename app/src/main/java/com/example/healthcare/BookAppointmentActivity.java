package com.example.healthcare;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Calendar;

public class BookAppointmentActivity extends AppCompatActivity {

    EditText ed1, ed2, ed3, ed4;
    TextView tv;
    private DatePickerDialog datePickerDialog;
    private TimePickerDialog timePickerDialog;
    private Button dateButton, timeButton, btnBook, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_appointment);

        tv = findViewById(R.id.textViewAppTitle);
        ed1 = findViewById(R.id.editTextAppFullName);
        ed2 = findViewById(R.id.editTextAppAddress);
        ed3 = findViewById(R.id.editTextAppContactNumber);
        ed4 = findViewById(R.id.editTextAppFees);
        dateButton = findViewById(R.id.buttonAppDate);
        timeButton = findViewById(R.id.buttonAppTime);
        btnBook = findViewById(R.id.buttonBookAppointment);
        btnBack = findViewById(R.id.buttonAppBack);

        Intent it = getIntent();
        String title = it.getStringExtra("text1");
        String fullname = it.getStringExtra("text2");
        String address = it.getStringExtra("text3");
        String contact = it.getStringExtra("text4");
        String fees = it.getStringExtra("text5");

        if (title != null) tv.setText(title);
        if (fullname != null) ed1.setText(fullname);
        if (address != null) ed2.setText(address);
        if (contact != null) ed3.setText(contact);
        if (fees != null) ed4.setText("Cons Fees : ₹ " + fees + "/-");

        // Clean modern datepicker
        initDatePicker();
        dateButton.setOnClickListener(view -> datePickerDialog.show());

        // Clean modern timepicker
        initTimePicker();
        timeButton.setOnClickListener(view -> timePickerDialog.show());

        btnBack.setOnClickListener(view -> finish());

        btnBook.setOnClickListener(view -> {
            Database db = new Database(getApplicationContext());
            SharedPreferences sharedpreferences = getSharedPreferences("shared_prefs", Context.MODE_PRIVATE);
            String username = sharedpreferences.getString("username", "");

            String dateStr = dateButton.getText().toString();
            String timeStr = timeButton.getText().toString();

            if (dateStr.equals("Select Date") || timeStr.equals("Select Time")) {
                Toast.makeText(getApplicationContext(), "Please select date and time", Toast.LENGTH_SHORT).show();
                return;
            }

            if (db.checkAppointmentExists(username, title + " => " + fullname, address, contact, dateStr, timeStr) == 1) {
                Toast.makeText(getApplicationContext(), "Appointment slot already booked! Please select another date/time.", Toast.LENGTH_LONG).show();
            } else {
                db.addOrder(username, title + " => " + fullname, address, contact, 0, dateStr, timeStr, Float.parseFloat(fees != null ? fees : "0"), "appointment");
                Toast.makeText(getApplicationContext(), "Your appointment is booked successfully!", Toast.LENGTH_LONG).show();
                startActivity(new Intent(BookAppointmentActivity.this, HomeActivity.class));
                finish();
            }
        });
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

    private void initTimePicker() {
        Calendar cal = Calendar.getInstance();
        int hrs = cal.get(Calendar.HOUR_OF_DAY);
        int mins = cal.get(Calendar.MINUTE);

        timePickerDialog = new TimePickerDialog(this, (view, h, m) -> {
            timeButton.setText(String.format("%02d:%02d", h, m));
        }, hrs, mins, true);
    }
}

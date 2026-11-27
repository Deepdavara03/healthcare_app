package com.example.healthcare;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class HealthArticlesDetailsActivity extends AppCompatActivity {

    TextView tvTitle, tvContent;
    ImageView img;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_health_articles_details);

        btnBack = findViewById(R.id.buttonHADBack);
        tvTitle = findViewById(R.id.textViewHADTitle);
        tvContent = findViewById(R.id.textViewHADContent);
        img = findViewById(R.id.imageViewHAD);

        Intent intent = getIntent();
        tvTitle.setText(intent.getStringExtra("text1"));
        int myImg = intent.getIntExtra("text2", R.drawable.ic_health1);
        img.setImageResource(myImg);

        String content = intent.getStringExtra("text3");
        if (content != null) {
            tvContent.setText(content);
        }

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}

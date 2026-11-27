package com.example.healthcare;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import com.example.healthcare.adapter.ArticleAdapter;
import com.example.healthcare.model.HealthArticleModel;

import java.util.ArrayList;

public class HealthArticlesActivity extends AppCompatActivity {

    private String[] titles = {
            "Walking Daily",
            "Home Remedies for Cold and Flu",
            "Stop Smoking",
            "Menstrual Cramps",
            "Healthy Diet"
    };

    private int[] images = {
            R.drawable.ic_health1,
            R.drawable.ic_health2,
            R.drawable.ic_health3,
            R.drawable.ic_health4,
            R.drawable.ic_health5
    };

    private String[] contents = {
            "Walking for 30 minutes every day has profound health benefits. It helps maintain a healthy weight, strengthens bones and muscles, enhances cardiovascular fitness, boosts endurance, and reduces the risk of heart disease, stroke, and type 2 diabetes.\n\n" +
                    "Additionally, brisk walking improves mental clarity, relieves stress, and elevates your overall mood through natural endorphin release.",

            "When dealing with common cold and seasonal flu, natural remedies provide soothing comfort and speed up recovery:\n\n" +
                    "• Stay well-hydrated with warm herbal teas, ginger water, and clear broths.\n" +
                    "• Inhale steam to relieve nasal congestion.\n" +
                    "• Gargle with warm salt water to relieve sore throat.\n" +
                    "• Get plenty of restful sleep to enable your immune system to fight off viruses.",

            "Choosing to quit smoking is one of the best decisions you can make for your longevity:\n\n" +
                    "• Within 20 minutes, your heart rate and blood pressure drop.\n" +
                    "• Within 12 hours, the carbon monoxide level in your bloodstream returns to normal.\n" +
                    "• Within weeks, lung function and circulation noticeably improve.\n\n" +
                    "Identify your triggers, practice deep breathing exercises, and reach out for support whenever cravings occur.",

            "Menstrual discomfort and cramps can be effectively relieved through safe, natural practices:\n\n" +
                    "• Apply a warm heating pad to your lower abdomen to ease muscle contractions.\n" +
                    "• Sip hot ginger or chamomile tea, which possess natural anti-inflammatory qualities.\n" +
                    "• Engage in gentle yoga postures and stretching.\n" +
                    "• Maintain adequate magnesium intake by consuming leafy greens, bananas, and almonds.",

            "A healthy, balanced diet forms the cornerstone of disease prevention and vibrant energy:\n\n" +
                    "• Fill half your plate with colorful vegetables and fresh fruits.\n" +
                    "• Choose whole grains such as oats, brown rice, and whole wheat over refined flours.\n" +
                    "• Include quality proteins such as lentils, beans, nuts, and yogurt in every meal.\n" +
                    "• Minimize refined sugar, excess sodium, and deep-fried processed snacks."
    };

    private RecyclerView recyclerView;
    private ArticleAdapter adapter;
    private ArrayList<HealthArticleModel> articleList;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_health_articles);

        btnBack = findViewById(R.id.buttonHABack);
        recyclerView = findViewById(R.id.recyclerViewHA);

        articleList = new ArrayList<>();
        for (int i = 0; i < titles.length; i++) {
            articleList.add(new HealthArticleModel(titles[i], images[i], contents[i]));
        }

        adapter = new ArticleAdapter(articleList, article -> {
            Intent it = new Intent(HealthArticlesActivity.this, HealthArticlesDetailsActivity.class);
            it.putExtra("text1", article.getTitle());
            it.putExtra("text2", article.getImageResId());
            it.putExtra("text3", article.getContent());
            startActivity(it);
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnBack.setOnClickListener(view -> finish());
    }
}

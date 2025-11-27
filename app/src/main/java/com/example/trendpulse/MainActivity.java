package com.example.trendpulse;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText etKeyword;
    private Spinner spinnerRisk;
    private Button btnGetIdeas;
    private RecyclerView rvIdeas;
    private TextView tvDisclaimer;

    private StockIdeaAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        etKeyword = findViewById(R.id.etKeyword);
        spinnerRisk = findViewById(R.id.spinnerRisk);
        btnGetIdeas = findViewById(R.id.btnGetIdeas);
        rvIdeas = findViewById(R.id.rvIdeas);
        tvDisclaimer = findViewById(R.id.tvDisclaimer);

        // Risk options
        String[] riskLevels = {"Any", "Low", "Medium", "High"};
        ArrayAdapter<String> riskAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                riskLevels
        );
        spinnerRisk.setAdapter(riskAdapter);

        // RecyclerView
        adapter = new StockIdeaAdapter(new ArrayList<>());
        rvIdeas.setLayoutManager(new LinearLayoutManager(this));
        rvIdeas.setAdapter(adapter);

        btnGetIdeas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String keyword = etKeyword.getText().toString().trim();
                String risk = spinnerRisk.getSelectedItem().toString();

                // Get ideas from our mock AI engine
                adapter.setIdeas(MockSentimentEngine.getIdeas(keyword, risk));
            }
        });
    }
}

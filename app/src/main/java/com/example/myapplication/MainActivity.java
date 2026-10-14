package com.example.myapplication;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.adapter.HistoryAdapter;
import com.example.myapplication.analyzer.TextMetricsCalculator;
import com.example.myapplication.model.HistoryItem;
import com.example.myapplication.model.TextMetrics;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class MainActivity extends AppCompatActivity {

    private TextInputLayout tilInput;
    private TextInputEditText etInput;
    private MaterialButton btnCalculate;
    private MaterialButton btnGenerateSample;
    private MaterialButton btnClearHistory;

    private TextView tvSentencesCount;
    private TextView tvWordsCount;
    private TextView tvCharactersCount;
    private TextView tvNumbersCount;

    private TextView tvEmptyHistory;
    private RecyclerView rvHistory;
    private HistoryAdapter historyAdapter;

    private final TextMetricsCalculator calculator = new TextMetricsCalculator();

    // Curated test sentences including official specification examples
    private static final String[] SAMPLE_SENTENCES = new String[]{
            "Labas rytas",
            "Rugsėjo 1 prasidėjo karas. Liūdna",
            "Antigravity ir Android Studio yra puikūs įrankiai! Ar sutinkate? 2026 metai atneša daug naujovių.",
            "Skaičiuojame 1, 2, 3... Ar tikrai veikia? Taip, puikiai!",
            "Programėlė sėkmingai atlieka visus 4 metrikų skaičiavimus."
    };
    private int currentSampleIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        setupListeners();
        setupRecyclerView();
    }

    private void initViews() {
        tilInput = findViewById(R.id.tilInput);
        etInput = findViewById(R.id.etInput);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnGenerateSample = findViewById(R.id.btnGenerateSample);
        btnClearHistory = findViewById(R.id.btnClearHistory);

        tvSentencesCount = findViewById(R.id.tvSentencesCount);
        tvWordsCount = findViewById(R.id.tvWordsCount);
        tvCharactersCount = findViewById(R.id.tvCharactersCount);
        tvNumbersCount = findViewById(R.id.tvNumbersCount);

        tvEmptyHistory = findViewById(R.id.tvEmptyHistory);
        rvHistory = findViewById(R.id.rvHistory);
    }

    private void setupRecyclerView() {
        historyAdapter = new HistoryAdapter(item -> {
            etInput.setText(item.getInputText());
            etInput.setSelection(etInput.getText() != null ? etInput.getText().length() : 0);
            tilInput.setError(null);
            Toast.makeText(this, R.string.history_item_restored, Toast.LENGTH_SHORT).show();
        });

        rvHistory.setLayoutManager(new LinearLayoutManager(this));
        rvHistory.setAdapter(historyAdapter);
        updateHistoryVisibility();
    }

    private void setupListeners() {
        btnCalculate.setOnClickListener(v -> calculateAndRecord());
        btnGenerateSample.setOnClickListener(v -> generateSampleSentence());
        btnClearHistory.setOnClickListener(v -> clearHistory());

        etInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (tilInput.getError() != null) {
                    tilInput.setError(null);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void calculateAndRecord() {
        CharSequence rawText = etInput.getText();
        String text = rawText != null ? rawText.toString() : "";

        // Requirement 4: check if input is empty and notify user
        if (text.trim().isEmpty()) {
            tilInput.setError(getString(R.string.error_empty_input));
            Toast.makeText(this, R.string.error_empty_input, Toast.LENGTH_SHORT).show();
            return;
        }

        tilInput.setError(null);

        // Requirement 1 & 5: Calculate metrics via reusable calculator
        TextMetrics metrics = calculator.calculateMetrics(text);
        displayMetrics(metrics);

        // Requirement 3: Record into runtime history
        HistoryItem historyItem = new HistoryItem(text, metrics);
        historyAdapter.addItem(historyItem);
        updateHistoryVisibility();
    }

    private void displayMetrics(TextMetrics metrics) {
        tvSentencesCount.setText(String.valueOf(metrics.getSentencesCount()));
        tvWordsCount.setText(String.valueOf(metrics.getWordsCount()));
        tvCharactersCount.setText(String.valueOf(metrics.getCharactersCount()));
        tvNumbersCount.setText(String.valueOf(metrics.getNumbersCount()));
    }

    private void generateSampleSentence() {
        String sample = SAMPLE_SENTENCES[currentSampleIndex];
        currentSampleIndex = (currentSampleIndex + 1) % SAMPLE_SENTENCES.length;

        etInput.setText(sample);
        etInput.setSelection(sample.length());
        tilInput.setError(null);
    }

    private void clearHistory() {
        if (historyAdapter.isEmpty()) {
            return;
        }
        historyAdapter.clearItems();
        updateHistoryVisibility();
        Toast.makeText(this, R.string.history_cleared, Toast.LENGTH_SHORT).show();
    }

    private void updateHistoryVisibility() {
        if (historyAdapter.isEmpty()) {
            tvEmptyHistory.setVisibility(View.VISIBLE);
            rvHistory.setVisibility(View.GONE);
        } else {
            tvEmptyHistory.setVisibility(View.GONE);
            rvHistory.setVisibility(View.VISIBLE);
        }
    }
}
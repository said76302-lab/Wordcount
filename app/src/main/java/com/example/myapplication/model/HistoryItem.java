package com.example.myapplication.model;

import androidx.annotation.NonNull;

/**
 * Model class representing a calculation history item.
 * Stores original input text, calculated metrics, and timestamp.
 */
public class HistoryItem {
    private final String inputText;
    private final TextMetrics metrics;
    private final long timestamp;

    public HistoryItem(@NonNull String inputText, @NonNull TextMetrics metrics) {
        this.inputText = inputText;
        this.metrics = metrics;
        this.timestamp = System.currentTimeMillis();
    }

    public HistoryItem(@NonNull String inputText, @NonNull TextMetrics metrics, long timestamp) {
        this.inputText = inputText;
        this.metrics = metrics;
        this.timestamp = timestamp;
    }

    @NonNull
    public String getInputText() {
        return inputText;
    }

    @NonNull
    public TextMetrics getMetrics() {
        return metrics;
    }

    public long getTimestamp() {
        return timestamp;
    }

    /**
     * Formats history entry matching the assignment specification:
     * „tekstas“ => sakiniai, žodžiai, ženklai, skaičiai
     */
    @NonNull
    public String getFormattedDisplay() {
        return "„" + inputText + "“ => " + metrics.toFormattedSummary();
    }
}

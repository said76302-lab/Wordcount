package com.example.myapplication.analyzer;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.myapplication.model.TextMetrics;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Reusable utility class for calculating text metrics:
 * - Number of sentences
 * - Number of words
 * - Number of characters
 * - Number of numeric values
 */
public class TextMetricsCalculator {

    // Matches standalone numbers including integers and decimals (e.g. 1, 42, 3.14, 10,5)
    private static final Pattern NUMBER_PATTERN = Pattern.compile("(?<!\\S)\\d+([.,]\\d+)?(?=[.,!?;:]*(\\s|$))");

    // Matches sentence boundary punctuation (. ! ?) followed by whitespace, avoiding decimal numbers like 3.14
    private static final Pattern SENTENCE_SPLIT_PATTERN = Pattern.compile("(?<=[!?]|(?<!\\d)\\.(?!\\d))\\s+");

    /**
     * Calculates all metrics for the provided input text.
     *
     * @param text Input string to analyze.
     * @return TextMetrics containing counts for sentences, words, characters, numbers.
     */
    @NonNull
    public TextMetrics calculateMetrics(@Nullable String text) {
        if (text == null || text.trim().isEmpty()) {
            return new TextMetrics(0, 0, 0, 0);
        }

        int charactersCount = countCharacters(text);
        int numbersCount = countNumbers(text);
        int wordsCount = countWords(text);
        int sentencesCount = countSentences(text);

        return new TextMetrics(sentencesCount, wordsCount, charactersCount, numbersCount);
    }

    /**
     * Total number of characters in the string as entered.
     */
    public int countCharacters(@NonNull String text) {
        return text.length();
    }

    /**
     * Counts numeric values in text.
     */
    public int countNumbers(@NonNull String text) {
        Matcher matcher = NUMBER_PATTERN.matcher(text);
        int count = 0;
        while (matcher.find()) {
            count++;
        }
        return count;
    }

    /**
     * Counts words in text.
     * Standalone numbers are counted as numbers, not words,
     * ensuring exact compatibility with specification example:
     * "Rugsėjo 1 prasidėjo karas. Liūdna" => 4 words, 1 number.
     */
    public int countWords(@NonNull String text) {
        String trimmed = text.trim();
        if (trimmed.isEmpty()) {
            return 0;
        }

        String[] tokens = trimmed.split("\\s+");
        int count = 0;

        for (String token : tokens) {
            // Strip trailing/leading punctuation
            String cleaned = token.replaceAll("^[^\\p{L}\\p{N}]+|[^\\p{L}\\p{N}]+$", "");
            if (cleaned.isEmpty()) {
                continue;
            }

            // If the token is purely a number, it belongs to numbers count, not words
            if (isPureNumber(cleaned)) {
                continue;
            }

            count++;
        }
        return count;
    }

    /**
     * Counts sentences based on sentence ending punctuation (. ! ?)
     * or non-empty trailing text, avoiding splitting on decimal points.
     */
    public int countSentences(@NonNull String text) {
        String trimmed = text.trim();
        if (trimmed.isEmpty()) {
            return 0;
        }

        String[] parts = SENTENCE_SPLIT_PATTERN.split(trimmed);
        int count = 0;
        for (String part : parts) {
            if (!part.trim().isEmpty()) {
                count++;
            }
        }

        return Math.max(count, 1);
    }

    private boolean isPureNumber(String token) {
        return token.matches("^\\d+([.,]\\d+)?$");
    }
}

package com.example.myapplication.model;

import androidx.annotation.NonNull;
import java.util.Objects;

/**
 * Model class representing calculated text metrics.
 * Holds counts for sentences, words, characters, and numbers.
 */
public class TextMetrics {
    private final int sentencesCount;
    private final int wordsCount;
    private final int charactersCount;
    private final int numbersCount;

    public TextMetrics(int sentencesCount, int wordsCount, int charactersCount, int numbersCount) {
        this.sentencesCount = sentencesCount;
        this.wordsCount = wordsCount;
        this.charactersCount = charactersCount;
        this.numbersCount = numbersCount;
    }

    public int getSentencesCount() {
        return sentencesCount;
    }

    public int getWordsCount() {
        return wordsCount;
    }

    public int getCharactersCount() {
        return charactersCount;
    }

    public int getNumbersCount() {
        return numbersCount;
    }

    /**
     * Formats metrics in the required compact format:
     * "sakinių, žodžių, ženklų, skaičių" e.g. "1, 2, 11, 0"
     */
    public String toFormattedSummary() {
        return sentencesCount + ", " + wordsCount + ", " + charactersCount + ", " + numbersCount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TextMetrics that = (TextMetrics) o;
        return sentencesCount == that.sentencesCount &&
                wordsCount == that.wordsCount &&
                charactersCount == that.charactersCount &&
                numbersCount == that.numbersCount;
    }

    @Override
    public int hashCode() {
        return Objects.hash(sentencesCount, wordsCount, charactersCount, numbersCount);
    }

    @NonNull
    @Override
    public String toString() {
        return "TextMetrics{" +
                "sentencesCount=" + sentencesCount +
                ", wordsCount=" + wordsCount +
                ", charactersCount=" + charactersCount +
                ", numbersCount=" + numbersCount +
                '}';
    }
}

package com.example.myapplication;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

import com.example.myapplication.analyzer.TextMetricsCalculator;
import com.example.myapplication.model.TextMetrics;

public class TextMetricsCalculatorTest {

    private TextMetricsCalculator calculator;

    @Before
    public void setUp() {
        calculator = new TextMetricsCalculator();
    }

    @Test
    public void testSpecificationExample1_LabasRytas() {
        // „Labas rytas“ => 1, 2, 11, 0
        String input = "Labas rytas";
        TextMetrics metrics = calculator.calculateMetrics(input);

        assertEquals("Sakinių skaičius", 1, metrics.getSentencesCount());
        assertEquals("Žodžių skaičius", 2, metrics.getWordsCount());
        assertEquals("Rašybos ženklų skaičius", 11, metrics.getCharactersCount());
        assertEquals("Skaičių skaičius", 0, metrics.getNumbersCount());
        assertEquals("Suformatuota santrauka", "1, 2, 11, 0", metrics.toFormattedSummary());
    }

    @Test
    public void testSpecificationExample2_Rugsejo1() {
        // „Rugsėjo 1 prasidėjo karas. Liūdna“ => 2, 4, 33, 1
        String input = "Rugsėjo 1 prasidėjo karas. Liūdna";
        TextMetrics metrics = calculator.calculateMetrics(input);

        assertEquals("Sakinių skaičius", 2, metrics.getSentencesCount());
        assertEquals("Žodžių skaičius", 4, metrics.getWordsCount());
        assertEquals("Rašybos ženklų skaičius", 33, metrics.getCharactersCount());
        assertEquals("Skaičių skaičius", 1, metrics.getNumbersCount());
        assertEquals("Suformatuota santrauka", "2, 4, 33, 1", metrics.toFormattedSummary());
    }

    @Test
    public void testEmptyAndWhitespaceInput() {
        TextMetrics empty = calculator.calculateMetrics("");
        assertEquals(0, empty.getSentencesCount());
        assertEquals(0, empty.getWordsCount());
        assertEquals(0, empty.getCharactersCount());
        assertEquals(0, empty.getNumbersCount());

        TextMetrics whitespace = calculator.calculateMetrics("    \n\t  ");
        assertEquals(0, whitespace.getSentencesCount());
        assertEquals(0, whitespace.getWordsCount());
        assertEquals(0, whitespace.getCharactersCount());
        assertEquals(0, whitespace.getNumbersCount());
    }

    @Test
    public void testMultiplePunctuationAndNumbers() {
        String input = "Ar žinai?! Yra 2026 metai. Testas 3.14!";
        TextMetrics metrics = calculator.calculateMetrics(input);

        assertEquals("Sakinių skaičius", 3, metrics.getSentencesCount());
        assertEquals("Skaičių skaičius", 2, metrics.getNumbersCount());
        assertTrue("Žodžių skaičius > 0", metrics.getWordsCount() > 0);
    }
}

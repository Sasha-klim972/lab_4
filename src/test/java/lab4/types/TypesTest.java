package lab4.types;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TypesTest {

    // ==========================================
    // ТЕСТИ ДЛЯ КЛАСУ Letter
    // ==========================================

    @Test
    void testLetterConstructorAndGetter() {
        Letter letter = new Letter('A');
        assertEquals('A', letter.getCharacter(), "Getter має повертати правильний символ");
    }

    @Test
    void testLetterToString() {
        Letter letter = new Letter('B');
        assertEquals("B", letter.toString(), "toString має повертати символ як String");
    }

    @Test
    void testMultipleLetters() {
        Letter[] letters = { new Letter('X'), new Letter('y'), new Letter('1') };
        assertEquals('X', letters[0].getCharacter());
        assertEquals('y', letters[1].getCharacter());
        assertEquals('1', letters[2].getCharacter());
    }

    // ==========================================
    // ТЕСТИ ДЛЯ КЛАСУ Punctuation
    // ==========================================

    @Test
    void testPunctuationConstructorAndGetter() {
        Punctuation p = new Punctuation("!");
        assertEquals("!", p.getOriginalString(), "Getter має повертати правильний розділовий знак");
    }

    @Test
    void testPunctuationToString() {
        Punctuation p = new Punctuation(".");
        assertEquals(".", p.toString(), "toString має повертати розділовий знак як String");
    }

    // ==========================================
    // ТЕСТИ ДЛЯ КЛАСУ Word
    // ==========================================

    @Test
    void testWordConstructorAndToString() {
        Word word = new Word("Hello");
        assertEquals("Hello", word.toString(), "Word має правильно збиратися з масиву літер");
    }

    @Test
    void testWordCompareTo() {
        Word word1 = new Word("Apple");
        Word word2 = new Word("Banana");
        Word word3 = new Word("Apple");

        assertTrue(word1.compareTo(word2) < 0, "Apple має бути меншим за Banana (за алфавітом)");
        assertEquals(0, word1.compareTo(word3), "Apple має дорівнювати Apple");
    }

    // ==========================================
    // ТЕСТИ ДЛЯ КЛАСУ Sentence
    // ==========================================

    @Test
    void testSentenceConstructorAndToString() {
        SentenceElement[] elements = {
                new Word("Hello"),
                new Word("world"),
                new Punctuation("!")
        };
        Sentence sentence = new Sentence(elements);
        // Оскільки в нашому класі немає автоматичного додавання пробілів, вони просто склеюються
        assertEquals("Helloworld!", sentence.toString(), "toString має об'єднати всі елементи речення");
    }

    // ==========================================
    // ТЕСТИ ДЛЯ КЛАСУ Text
    // ==========================================

    @Test
    void testTextConstructorCleansUpSpaces() {
        String input = "Hello   world! \t\t This is \t a test.";
        Text text = new Text(input);

        String expected = "Hello world! This is a test.";
        assertEquals(expected, text.toString(), "Text має замінити всі табуляції та зайві пробіли на один");
    }

    @Test
    void testTextToString() {
        String input = "Hi there!";
        Text text = new Text(input);
        assertEquals("Hi there!", text.toString(), "toString має повертати нормалізований текст");
    }
}
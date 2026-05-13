package lab4.types;

import java.util.Arrays;

public class Word implements SentenceElement, Comparable<Word> {
    private Letter[] letters;

    public Word(String wordString) {
        letters = new Letter[wordString.length()];
        for (int i = 0; i < wordString.length(); i++) {
            letters[i] = new Letter(wordString.charAt(i));
        }
    }

    @Override
    public String getOriginalString() {
        return this.toString();
    }

    public Letter[] getLetters() {
        return letters;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Letter l : letters) {
            sb.append(l.toString());
        }
        return sb.toString();
    }

    @Override
    public int compareTo(Word other) {
        return this.toString().compareToIgnoreCase(other.toString());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Word word = (Word) obj;
        return Arrays.equals(this.letters, word.letters);
    }
}
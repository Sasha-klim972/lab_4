package lab4.types;

public class Punctuation implements SentenceElement {
    private String symbol;

    public Punctuation(String symbol) {
        this.symbol = symbol;
    }

    @Override
    public String getOriginalString() {
        return symbol;
    }

    @Override
    public String toString() {
        return symbol;
    }
}
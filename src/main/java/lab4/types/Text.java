package lab4.types;
public class Text {
    private String rawString;

    public Text(String rawText) {
        this.rawString = rawText.replaceAll("[\\t\\s]+", " ").trim();
    }

    @Override
    public String toString() {
        return rawString;
    }
}
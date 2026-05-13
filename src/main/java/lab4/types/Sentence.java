package lab4.types;
public class Sentence {
    private SentenceElement[] elements;

    public Sentence(SentenceElement[] elements) {
        this.elements = elements;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (SentenceElement el : elements) {
            sb.append(el.getOriginalString());
        }
        return sb.toString();
    }
}
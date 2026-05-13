package lab4.types;

public class Letter {
    private char myChar;

    public Letter(char myChar) {
        this.myChar = myChar;
    }

    public char getCharacter() {
        return myChar;
    }
    @Override
    public String toString() {
        return String.valueOf(myChar);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Letter letter = (Letter) obj;
        return myChar == letter.myChar;
    }
}
package lab4;

import lab4.types.Word;
import java.util.Objects;

public class Clothing {
    private Word name;
    private Word brand;
    private double price;
    private Word size;
    private Word color;

    public Clothing(Word name, Word brand, double price, Word size, Word color) {
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.size = size;
        this.color = color;
    }

    public Word getName() { return name; }
    public Word getBrand() { return brand; }
    public double getPrice() { return price; }
    public Word getSize() { return size; }
    public Word getColor() { return color; }

    @Override
    public String toString() {
        return String.format("%-10s | %-8s | %.2f грн | %-2s | %-6s",
                name, brand, price, size, color);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Clothing other = (Clothing) obj;

        return Double.compare(other.price, price) == 0 &&
                Objects.equals(name, other.name) &&
                Objects.equals(brand, other.brand) &&
                Objects.equals(size, other.size) &&
                Objects.equals(color, other.color);
    }
}
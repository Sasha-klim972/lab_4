package lab4;

import lab4.types.Word;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ClothingTest {

    @Test
    void testEqualsSameObjects() {
        Clothing c1 = new Clothing(new Word("Худі"), new Word("Puma"), 1500.0, new Word("L"), new Word("Чорний"));
        Clothing c2 = new Clothing(new Word("Худі"), new Word("Puma"), 1500.0, new Word("L"), new Word("Чорний"));

        assertEquals(c1, c2, "Об'єкти з однаковими значеннями полів мають бути ідентичними");
    }

    @Test
    void testEqualsDifferentPrice() {
        Clothing c1 = new Clothing(new Word("Худі"), new Word("Puma"), 1500.0, new Word("L"), new Word("Чорний"));
        Clothing c2 = new Clothing(new Word("Худі"), new Word("Puma"), 2000.0, new Word("L"), new Word("Чорний"));

        assertNotEquals(c1, c2, "Об'єкти з різною ціною не повинні дорівнювати один одному");
    }

    @Test
    void testEqualsDifferentBrand() {
        Clothing c1 = new Clothing(new Word("Худі"), new Word("Puma"), 1500.0, new Word("L"), new Word("Чорний"));
        Clothing c2 = new Clothing(new Word("Худі"), new Word("Nike"), 1500.0, new Word("L"), new Word("Чорний"));
        assertNotEquals(c1, c2, "Об'єкти з різними брендами не повинні дорівнювати один одному");
    }
}
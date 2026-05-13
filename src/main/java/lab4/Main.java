package lab4;
import lab4.types.Text;
import lab4.types.Word;
import java.util.Arrays;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- 1. Перевірка класу Text (очищення пробілів) ---");
        String dirtyText = "Це   текст \t\t із   зайвими \t пробілами.";
        Text cleanText = new Text(dirtyText);
        System.out.println("Оригінал: '" + dirtyText + "'");
        System.out.println("Очищено : '" + cleanText + "'\n");

        Clothing[] items = {
                new Clothing(new Word("Футболка"), new Word("Nike"), 850.0, new Word("M"), new Word("Білий")),
                new Clothing(new Word("Джинси"), new Word("Levis"), 3200.0, new Word("L"), new Word("Синій")),
                new Clothing(new Word("Худі"), new Word("Adidas"), 1800.0, new Word("S"), new Word("Сірий")),
                new Clothing(new Word("Шорти"), new Word("Puma"), 650.0, new Word("M"), new Word("Чорний"))
        };

        System.out.println("--- 2. Оригінальний масив одягу ---");
        linesOut(items);

        System.out.println("\n--- 3. Відсортовано за ЦІНОЮ (зростання) ---");
        Arrays.sort(items, Comparator.comparingDouble(Clothing::getPrice));
        linesOut(items);

        System.out.println("\n--- 4. Відсортовано за БРЕНДОМ (спадання) ---");
        Arrays.sort(items, Comparator.comparing(Clothing::getBrand).reversed());
        linesOut(items);

        System.out.println("\n--- 5. Пошук об'єкта ---");
        Clothing target = new Clothing(new Word("Худі"), new Word("Adidas"), 1800.0, new Word("S"), new Word("Сірий"));
        System.out.println("Шукаємо: " + target);

        boolean found = false;
        for (int i = 0; i < items.length; i++) {
            if (items[i].equals(target)) {
                System.out.println("✅ Об'єкт знайдено на індексі: " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("❌ Об'єкт не знайдено.");
        }
    }

    public static void linesOut(Clothing[] items){
        for (Clothing c : items) {
            System.out.println(c);
        }
    }
}
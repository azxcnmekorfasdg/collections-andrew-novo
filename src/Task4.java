import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Task4 {
    public static void checkUnique() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите слово: ");
        String word = scanner.nextLine();
        scanner.close();

        String lowerWord = word.toLowerCase();
        Set<Character> seen = new HashSet<>();
        Character firstDuplicate = null;

        for (int i = 0; i < lowerWord.length(); i++) {
            char ch = lowerWord.charAt(i);
            if (seen.contains(ch)) {
                firstDuplicate = ch;
                break;
            }
            seen.add(ch);
        }

        if (firstDuplicate == null) {
            System.out.println("Все символы уникальны.");
        } else {
            System.out.println("Первый повтор символа: (" + firstDuplicate + ")");
        }
    }
}
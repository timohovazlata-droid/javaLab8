import java.util.Scanner;

public class CensorshipFilter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть текст: ");
        String input = scanner.nextLine();

        String[] bannedWords = {"badword", "fuck", "shit"};
        String result = input;

        for (String word : bannedWords) {
            result = result.replaceAll("(?i)" + word, "***");
        }

        System.out.println("Результат: " + result);
    }
}

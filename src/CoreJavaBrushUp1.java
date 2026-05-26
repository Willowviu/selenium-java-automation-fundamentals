import java.util.Scanner;

public class CoreJavaBrushUp1 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a word:");
        String word = scanner.next();

        char[] characters = word.toCharArray();

        for (char character : characters) {
            System.out.println(character);
        }

        scanner.close();
    }
}
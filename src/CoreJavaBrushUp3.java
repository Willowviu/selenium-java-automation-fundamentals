public class CoreJavaBrushUp3 {

    public static void main(String[] args) {

        // In Java, Strings are objects that represent a sequence of characters.
        String text = "Sky is the limit";

        String[] splittedString = text.split("is");

        System.out.println(splittedString[0]);
        System.out.println(splittedString[1]);
        System.out.println(splittedString[1].trim());

        // Print character by character
        for (int i = 0; i < text.length(); i++) {
            System.out.println(text.charAt(i));
        }

        // Print character by character in reverse
        for (int i = text.length() - 1; i >= 0; i--) {
            System.out.println(text.charAt(i));
        }
    }
}
public class PalindromeChecker {

    public static boolean isPalindrome(String text) {
        String cleanedText = cleanText(text);

        if (cleanedText.isEmpty()) {
            return false;
        }

        Pila stack = new Pila(cleanedText.length());

        for (int i = 0; i < cleanedText.length(); i++) {
            stack.push(cleanedText.charAt(i));
        }

        for (int i = 0; i < cleanedText.length(); i++) {
            char originalChar = cleanedText.charAt(i);
            char stackChar = stack.pop();

            if (originalChar != stackChar) {
                return false;
            }
        }

        return true;
    }

    private static String cleanText(String text) {
        StringBuilder cleaned = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (Character.isLetterOrDigit(c)) {
                cleaned.append(Character.toLowerCase(c));
            }
        }

        return cleaned.toString();
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("Anita lava la tina")); // true
        System.out.println(isPalindrome("Hola")); // false
        System.out.println(isPalindrome("A man a plan a canal Panama")); // true
        System.out.println(isPalindrome("racecar")); // true
        System.out.println(isPalindrome("hello")); // false
    }
}

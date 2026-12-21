
import java.util.HashSet;
import java.util.Set;

public class FirstRepeatingCharacter {

    public static void main(String[] args) {

        String input = "programming";

        Character result = findFirstRepeating(input);

        if (result != null) {
            System.out.println("First repeating character: " + result);
        } else {
            System.out.println("No repeating character found");
        }
    }

    public static Character findFirstRepeating(String input) {

        // Handle null or empty input
        if (input == null || input.isEmpty()) {
            return null;
        }

        // HashSet stores characters already visited
        Set<Character> seen = new HashSet<>();

        // Traverse the string from left to right
        for (char ch : input.toCharArray()) {

            // If character already exists, it is repeating
            if (!seen.add(ch)) {
                return ch;
            }
        }

        // No repeating character found
        return null;
    }
}

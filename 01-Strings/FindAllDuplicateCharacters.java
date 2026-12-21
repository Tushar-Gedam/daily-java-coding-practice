
import java.util.LinkedHashMap;
import java.util.Map;

public class FindAllDuplicateCharacters {

    public static void main(String[] args) {

        String input = "programming";

        Map<Character, Integer> frequencyMap = new LinkedHashMap<>();

        // Count the frequency of each character
        for (char ch : input.toCharArray()) {
            frequencyMap.put(ch, frequencyMap.getOrDefault(ch, 0) + 1);
        }

        // Print only duplicate characters
        System.out.println("Duplicate characters:");

        for (Map.Entry<Character, Integer> entry : frequencyMap.entrySet()) {

            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " = " + entry.getValue());
            }
        }
    }
}

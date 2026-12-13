import java.util.HashMap;
import java.util.Map;

public class Task4 {
    public static void main(String[] args) {
        String text = "Java is cool, and java collections are very useful. Collections help work with data!";

        String[] words = text.toLowerCase().split("[^a-z]+");
        Map<String, Integer> map = new HashMap<>();

        for (String w : words) {
            if (!w.isEmpty()) {
                map.put(w, map.getOrDefault(w, 0) + 1);
            }
        }

        System.out.println("Различные слова: " + map.keySet());
        System.out.println("Частота слов:");
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
package ass4;
import java.io.*;
import java.util.*;
public class q1 {
    public static void main(String[] args) {
        File file = new File("story.txt");
        Map<String, Integer> map = new HashMap<>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line1;
            while ((line1 = br.readLine()) != null) {

                line1 = line1.toLowerCase().replaceAll("[^a-z ]", "").trim();

                if (line1.isEmpty()) {
                    continue;
                }

                String[] words = line1.split("\\s+");

                for (String word : words) {
                    if (map.containsKey(word)) {
                        map.put(word, map.get(word) + 1);
                    } else {
                        map.put(word, 1);
                    }
                }
            }

            br.close();

            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                System.out.println(entry.getKey() + " appears " +
                        entry.getValue() + " times");
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }
}

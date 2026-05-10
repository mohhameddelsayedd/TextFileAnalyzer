import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class TextFileAnalyzer {

    public static void analyzeFile(String filePath) {

        int lines = 0;
        int words = 0;
        int characters = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = reader.readLine()) != null) {
                lines++;

                characters += line.length();

                // تقسيم الكلمات
                String[] wordList = line.trim().split("\\s+");
                if (!line.trim().isEmpty()) {
                    words += wordList.length;
                }
            }

            System.out.println("\n===== File Analysis =====");
            System.out.println("Lines: " + lines);
            System.out.println("Words: " + words);
            System.out.println("Characters: " + characters);

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // البحث عن كلمة
    public static void searchWord(String filePath, String searchWord) {

        int count = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] words = line.toLowerCase().split("\\s+");

                for (String word : words) {
                    if (word.equals(searchWord.toLowerCase())) {
                        count++;
                    }
                }
            }

            System.out.println("The word \"" + searchWord + "\" appears " + count + " times.");

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter file path: ");
        String filePath = input.nextLine();

        analyzeFile(filePath);

        System.out.print("\nEnter a word to search: ");
        String word = input.nextLine();

        searchWord(filePath, word);

        input.close();
    }
}
import java.nio.file.*;
import java.io.IOException;
import java.util.List;
public class task2 {

    public static void main(String[] args) {
        String fileName = "example.txt";
        writeFile(fileName, "Hello! This is the initial content.\nThis is the second line.");
        System.out.println("--- Initial File Content ---");
        readFile(fileName);
        modifyFile(fileName, "initial content", "updated content");
        System.out.println("\n--- Modified File Content ---");
        readFile(fileName);
    }
    public static void writeFile(String path, String content) {
        try {
            Files.writeString(Path.of(path), content);
            System.out.println("Success: File written to " + path);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }

    public static void readFile(String path) {
        try {
            List<String> lines = Files.readAllLines(Path.of(path));
            for (String line : lines) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
    public static void modifyFile(String path, String oldText, String newText) {
        try {
            Path filePath = Path.of(path);
            String content = Files.readString(filePath);
            String updatedContent = content.replace(oldText, newText);
            updatedContent += "\n[Note: This line was appended during modification.]";
            Files.writeString(filePath, updatedContent);
            System.out.println("\nSuccess: File modified (Replaced '" + oldText + "')");
        } catch (IOException e) {
            System.err.println("Error modifying file: " + e.getMessage());
        }
    }
} 


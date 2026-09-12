import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ReadString {

    public static void main(String[] args) {

        Path file = Path.of("data/log.log");

        try {
            String content = Files.readString(file);
            System.out.println(content);

            System.out.println(content);

        } catch (IOException e) {
            System.out.println("Could not read file.");
        }
    }
}
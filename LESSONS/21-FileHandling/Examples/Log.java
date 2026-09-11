import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.Files;
import java.util.Scanner;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.io.IOException;

public class Log {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter you name: ");
            String name = input.nextLine();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate today = LocalDate.now();
            String formattedDate = today.format(formatter);
            String formattedLog = "[" + formattedDate + "] " + name + " Logged in\n";

            Path directory = Path.of("data");
            Files.createDirectories(directory);
            Path logFile = directory.resolve("log.log");
            Files.writeString(logFile, formattedLog, StandardOpenOption.CREATE, StandardOpenOption.APPEND);

        } catch (IOException e) {
            System.out.println("Failed to log");
        }
    }
}

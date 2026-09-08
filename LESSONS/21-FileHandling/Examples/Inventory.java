import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Inventory {
    public static void main(String[] args){
        Path directory = Path.of("data");

        if(!Files.isDirectory(directory)){
            try {
                Files.createDirectory(directory);
                System.out.println("Created "+directory);
            } catch (IOException e) {
                System.out.println("Can't create " +directory);
            }

        }

        String fileName = "";
        try(Scanner input = new Scanner(System.in)) {
            while (true) {
                System.out.print("Enter the file name: ");
                fileName = input.next();
                if(fileName.endsWith(".txt")){
                    break;
                }
                System.out.println("Please enter a txt file");
                
            }

            Path filePath = directory.resolve(fileName);

            Files.createFile(filePath);
            System.out.println("File created successfully: "+filePath);
            
        }catch(InputMismatchException e){
            System.out.println("Invalid input");
        } catch (IOException e) {
            System.out.println("Failed to create file");
        }
    }
}

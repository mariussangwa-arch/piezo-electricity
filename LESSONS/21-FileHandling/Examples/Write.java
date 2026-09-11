import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.Scanner;

public class Write {
    public static void main(String[] args){

        try(Scanner input = new Scanner(System.in)) {

            System.out.print("Enter the name of the file to write: ");
            Path fileName = Path.of("data/"+input.nextLine());

            if(!Files.exists(fileName)){
                System.out.println("The file doesn't exists");
                return ;
            }
            System.out.print("Enter the content: ");
            String content = input.nextLine();

            System.out.println(content);


            Files.writeString(fileName,content);
            System.out.println("Written to the file");
        } catch (IOException e) {
           System.out.println("Failed to write to teh file");
        }
    }
}

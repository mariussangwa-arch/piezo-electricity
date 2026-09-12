import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;


public class ReadAllLines {
    public static void main(String[] args){

        Path fileToRead = Path.of("Log.java");
        try {
            List<String> Lines = Files.readAllLines(fileToRead);
            for(String line: Lines){
                System.out.println(line);
            }

            for(int i =0; i<Lines.size(); i++){
                System.out.println("Line " + (i+1) +" : " + Lines.toArray()[i]);
            }
        } catch (IOException e) {
            System.out.println("Failed to read the file" +e);
        }

    }
}

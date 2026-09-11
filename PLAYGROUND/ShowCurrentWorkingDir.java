package PLAYGROUND;
import java.nio.file.Path;
import java.io.IOException;
import java.nio.file.Files;


public class ShowCurrentWorkingDir  {
    public static void main(String[] args){
        Path path = Path.of("ShowCurrentWorkingDir.java");
        Path path2 = Path.of("data/");
        
        try {
            Files.createDirectory(path2);
            System.out.println("Directory created successfully");
        } catch (IOException e) {
            System.out.println("Could not create directory "+ e);
        }

        if(Files.exists(path.toAbsolutePath())){
            System.out.println("The file exists: " + path.toAbsolutePath());
        }else{
            System.out.println("The file doesn't exist");
        }

        if(Files.isRegularFile(path)){
            System.out.println(path + " is a regular file");
        }
        System.out.println(System.getProperty("user.dir"));
        System.out.println(path2.toAbsolutePath());
    }
    
}

import java.util.InputMismatchException;
import java.util.Scanner;
public class Try_with_resources {
    public static void main(String[] args){
        try(Scanner input = new Scanner(System.in)){
            System.out.print("Enter a number: ");
            int number = input.nextInt();
            System.out.println("You entered "+number);
        }catch(InputMismatchException e){
            System.err.print("You should enter a valid number");
        }
    }
}

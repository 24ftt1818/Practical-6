import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class SimpleLoginValidation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("");

        System.out.println("Please enter your username :");
        String username = input.nextLine();

        System.out.println("Please enter the password :");
        String pass = input.nextLine();

        String realName = "Ahmad Ali";
        String realPass = "12345";

        LocalDateTime ldt = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:MM:ss");
        String time = ldt.format(formatter);
        

        if (username.equals(realName) ){
            if (pass.equals(realPass)){
                System.out.println("Welcome " + username + ". " + "The time is " + time);
                System.out.println("");

            }
            else {
                System.out.println("Error: Password does not match.\n");
                
            }

        }
        else {
            System.out.println("Error: Invalid Username.\n");
            
        }

    }
    
}

import java.util.Scanner;

public class SimpleCalculatorUsingSwitch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("");

        System.out.print("Enter an artithmetic expression: ");
        int no1 = input.nextInt();
        String operator = input.next();
        int no2 = input.nextInt();

        
        switch (operator) {
            case "+": System.out.println("The sum is " + (no1 + no2) + "\n");
                break;
        
            case "-": System.out.println("The substraction is " + (no1 - no2) + "\n");
                break;

            case "*": System.out.println("The multiplaction is " + (no1 * no2) + "\n");
                break;

            case "/": if (no2 == 0){
                System.out.println("Math error: The divisor cannot be Zero\n");
            
            }
            else{
                System.out.println("The division is " + (no1 / no2) + "\n");
            }
                break;
        }
    }
    
}

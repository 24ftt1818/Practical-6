import java.util.Scanner;

public class AddFourNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("");

        int randomNo1 = (int)(Math.random()*99);
        int randomNo2 = (int)(Math.random()*99);
        int randomNo3 = (int)(Math.random()*99);
        int randomNo4 = (int)(Math.random()*99);

        System.out.print("What is " + randomNo1 + " + " + randomNo2 + " + " + randomNo3 + " + " + randomNo4 +"?\n" );

        int ans = input.nextInt();

        int trueAns = randomNo1 + randomNo2 + randomNo3 + randomNo4;

        if (ans == trueAns){
            System.out.println("Well done, you are correct!");
            System.out.println("");
        }
        else {
            System.out.println("Nice try, the sum should be " + trueAns);
            System.out.println("");
        }


    }
    
}

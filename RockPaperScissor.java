import java.util.Scanner;

public class RockPaperScissor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("");

        System.out.println("Enter rock (0), paper (1), scissor (2)");
        int pick = input.nextInt();


        int randomNum = (int) (Math.random() * 100);

        int randomNumGen = randomNum % 3;

        if (randomNumGen == 0 && pick == 0){
            System.out.println("The computer is rock. You are Scissor. You lose.");

        }
        if (randomNumGen == 0 && pick == 1){
            System.out.println("The computer is rock. You are rock. It is draw.");

        }
        if (randomNumGen == 0 && pick == 2){
            System.out.println("The computer is rock. You are paper. You win.");

        }
        if (randomNumGen == 1 && pick == 0){
            System.out.println("The computer is paper. You are Scissor. You win.");

        }
        if (randomNumGen == 1 && pick == 1){
            System.out.println("The computer is paper. You are rock. You lose.");

        }
        if (randomNumGen == 1 && pick == 2){
            System.out.println("The computer is paper. You are paper. It is a draw.");

        }

        if (randomNumGen == 2 && pick == 0){
            System.out.println("The computer is scissor. You are Scissor. It is draw.");

        }
        if (randomNumGen == 2 && pick == 1){
            System.out.println("The computer is scissor. You are rock. You win.");

        }
        if (randomNumGen == 2 && pick == 2){
            System.out.println("The computer is scissor. You are paper. You lose.");

        }

        
        



    }
    


}

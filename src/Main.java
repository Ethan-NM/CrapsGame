import java.util.Scanner;
import java.util.Random;

public class Main{
    static int rollDice(Random gen){
        return gen.nextInt(0,6) + 1;
    }

    static void main(String[] args){
        Random gen = new Random();
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        int currentSum;

        do{
            int dice1 = rollDice(gen);
            int dice2 = rollDice(gen);

            currentSum = dice1+dice2;

            System.out.println("Your dice roll: " + dice1 + " and " + dice2 + ". Giving: " + currentSum);

            if(currentSum == 2 || currentSum == 3 || currentSum == 12){
                //Lose

                System.out.println("You rolled " + currentSum + ". Craps! You lose.");
            }else if(currentSum == 7 || currentSum == 11){
                //Natural, win

                System.out.println("You rolled " + currentSum + ". Natural! You win.");
            }else{
                //Pointer

                boolean point = true;

                do{
                    int dice1_ = rollDice(gen);
                    int dice2_ = rollDice(gen);

                    int currentSum_ = dice1_+dice2_;

                    System.out.println("Your dice roll: " + dice1_ + " and " + dice2_ + ". Giving " + currentSum_ + " You need " + currentSum +".");

                    if(currentSum_ == 7){
                        //Lose

                        System.out.println("You rolled a 7! You lose.");
                        point = false;
                    }else if(currentSum_==currentSum){
                        System.out.println("You rolled " + currentSum + ". You win point!");
                        point = false;
                    }

                }while(point);
            }

            boolean waiting = true;

            do{
                System.out.println("Would you like to play again? (Y/N)");
                String choice = scanner.nextLine();

                if(choice.equalsIgnoreCase("Y")){
                    //Continue
                    waiting = false;
                }else if(choice.equalsIgnoreCase("N")){
                    System.out.println("Goodbye!");
                    waiting = false;
                    running = false;
                }else{
                    System.out.println("Failed to input valid answer: " + choice);
                }
            }while(waiting);

        }while(running);

        scanner.close();
    }
}

import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame
{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        Random  r = new Random();
        int num = r.nextInt(1, 101);
        int guess=0;
        int attempt = 0;

        System.out.println("welcome to number guessing game !");
        System.out.println("guess number between  one to hundred");

        while (guess != num)
        
        {
            System.out.print("enter your guess=");
            guess=sc.nextInt();
            attempt++;
            if(guess> num)
            {
                System.out.println("the guess is very high, try again");

            }
            else if (guess<num)

            {
                System.out.println("the guess is very low, try again");


            }
            else if(guess == num)
            {
                System.out.println("congratulations,guess is correct");
            }

            else
            {
                System.out.println("invalid input,enter correct input");

            }

        }
        System.out.println("number of attempts=" +attempt);
        sc.close();




    }
}
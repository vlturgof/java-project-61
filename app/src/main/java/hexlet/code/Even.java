package hexlet.code;

import java.util.Random;
import java.util.Scanner;

public class Even {
    public static void startEvenGame() {
        String user = Cli.getUserName();

        System.out.println("Answer 'yes' if the number is even, otherwise answer 'no'.");

        evenGameLoop(user);
    }

    public static boolean isEven(int num) {
        return num % 2 == 0;
    }

    public static void evenGameLoop(String user) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        int correctCount = 0;

        while (correctCount < 3) {
            int num = random.nextInt(100);
            System.out.println("Question: " + num);
            System.out.print("Your answer: ");
            String answer = input.nextLine();
            if (isEven(num) && answer.equals("yes")) {
                System.out.println("Correct!");
                correctCount++;
            } else if (!isEven(num) && answer.equals("no")) {
                System.out.println("Correct!");
                correctCount++;
            } else {
                System.out.println("'yes' is wrong answer ;(. Correct answer was 'no'.");
                System.out.println("Let's try again, %s!".formatted(user));
                break;
            }
        }

        if (correctCount == 3) {
            System.out.println("Congratulations, %s!".formatted(user));
        }
    }
}

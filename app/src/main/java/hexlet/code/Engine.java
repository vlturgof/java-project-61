package hexlet.code;

import java.util.Scanner;

public class Engine {
    public static final int ROUNDS_COUNT = 3;

    public static void run(String rules, String[][] gameRounds, Scanner reader) {
        System.out.println("Welcome to the Brain Games!");
        System.out.print("May I have your name? ");
        String user = reader.nextLine();
        System.out.println("Hello, %s!".formatted(user));
        System.out.println(rules);

        for (int i = 0; i < ROUNDS_COUNT; i++) {
            String question = gameRounds[i][0];
            String correctAnswer = gameRounds[i][1];

            System.out.println("Question: " + question);
            System.out.print("Your answer: ");

            String userAnswer = reader.nextLine();

            if (!userAnswer.equals(correctAnswer)) {
                System.out.println(
                        "'%s' is wrong answer ;(. Correct answer was '%s'."
                                .formatted(userAnswer, correctAnswer));
                System.out.println("Let's try again, %s!".formatted(user));
                return;
            }
            System.out.println("Correct!");
        }
        System.out.println("Congratulations, %s!".formatted(user));
    }
}

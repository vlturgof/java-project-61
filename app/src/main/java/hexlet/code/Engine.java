package hexlet.code;

import java.util.Scanner;

public class Engine {
    static final int ROUNDS_COUNT = 3;

    public static void run(Game game, Scanner reader) {
        System.out.println("Welcome to the Brain Games!");
        System.out.print("May I have your name? ");
        String user = reader.nextLine();
        System.out.println("Hello, %s!".formatted(user));
        System.out.println(game.getRules());

        for (int i = 0; i < ROUNDS_COUNT; i++) {
            String question = game.getQuestion();
            System.out.println("Question: " + question);
            System.out.print("Your answer: ");

            String userAnswer = reader.nextLine();
            String correctAnswer = game.getCorrectAnswer(question);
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

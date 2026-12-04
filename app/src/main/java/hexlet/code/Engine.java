package hexlet.code;

import java.util.Scanner;

public class Engine {
    static final int ROUNDS_COUNT = 3;

    public static String greeting(Scanner input) {
        System.out.println("\nWelcome to the Brain Games!");
        System.out.print("May I have your name? ");
        String userName = getUserName(input);
        System.out.println("Hello, %s!".formatted(userName));
        return userName;
    }

    public static String getUserName(Scanner input) {
        return input.nextLine();
    }

    public static void run(Game game) {
        Scanner input = new Scanner(System.in);
        String user = greeting(input);
        System.out.println(game.getRules());
        for (int i = 0; i < ROUNDS_COUNT; i++) {
            String question = game.getQuestion();
            System.out.println("Question: " + question);
            System.out.flush();
            System.out.print("Answer: ");
            System.out.flush();
            String userAnswer = input.nextLine();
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

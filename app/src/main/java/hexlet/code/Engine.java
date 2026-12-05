package hexlet.code;

import java.io.BufferedReader;
import java.io.IOException;

public class Engine {
    static final int ROUNDS_COUNT = 3;

    public static String greeting(BufferedReader reader) throws IOException {
        System.out.println("\nWelcome to the Brain Games!");
        System.out.print("May I have your name? ");
        String userName = getUserName(reader);
        System.out.println("Hello, %s!".formatted(userName));
        System.out.flush();
        return userName;
    }

    public static String getUserName(BufferedReader reader) throws IOException {
        return reader.readLine();
    }

    public static void run(Game game, BufferedReader reader) throws IOException {
        String user = greeting(reader);
        System.out.println(game.getRules());
        System.out.flush();
        for (int i = 0; i < ROUNDS_COUNT; i++) {
            String question = game.getQuestion();
            System.out.println("Question: " + question);
            System.out.flush();
            System.out.print("Answer: ");
            System.out.flush();
            String userAnswer = reader.readLine();
            String correctAnswer = game.getCorrectAnswer(question);
            if (!userAnswer.equals(correctAnswer)) {
                System.out.println(
                        "'%s' is wrong answer ;(. Correct answer was '%s'."
                                .formatted(userAnswer, correctAnswer));
                System.out.println("Let's try again, %s!".formatted(user));
                return;
            }
            System.out.println("Correct!");
            System.out.flush();
        }
        System.out.println("Congratulations, %s!".formatted(user));
    }
}

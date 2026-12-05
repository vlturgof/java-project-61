package hexlet.code;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

public class Engine {
    static final int ROUNDS_COUNT = 3;

    public static String greeting(BufferedReader reader) throws IOException {
        PrintWriter out = new PrintWriter(System.out, true); // autoFlush = true
        out.println("\nWelcome to the Brain Games!");
        out.print("May I have your name? ");
        out.flush();
        String userName = getUserName(reader);
        out.println("Hello, %s!".formatted(userName));
        return userName;
    }

    public static String getUserName(BufferedReader reader) throws IOException {
        return reader.readLine();
    }

    public static void run(Game game, BufferedReader reader) throws IOException {
        PrintWriter out = new PrintWriter(System.out, true);
        String user = greeting(reader);
        out.println(game.getRules());
        for (int i = 0; i < ROUNDS_COUNT; i++) {
            String question = game.getQuestion();
            out.println("Question: " + question);
            out.print("Your answer: ");
            out.flush();
            String userAnswer = reader.readLine();
            String correctAnswer = game.getCorrectAnswer(question);
            if (!userAnswer.equals(correctAnswer)) {
                out.println(
                        "'%s' is wrong answer ;(. Correct answer was '%s'."
                                .formatted(userAnswer, correctAnswer));
                out.println("Let's try again, %s!".formatted(user));
                return;
            }
            out.println("Correct!");
        }
        out.println("Congratulations, %s!".formatted(user));
    }
}

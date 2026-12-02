package hexlet.code.games;

import hexlet.code.Game;
import java.util.Random;

public class Calc implements Game {
    public String getRules() {
        return "What is the result of the expression?";
    }

    public String getQuestion() {
        Random random = new Random();
        int num1 = random.nextInt(100);
        int num2 = random.nextInt(100);
        Character[] chars = {'-', '+', '*'};
        Character operator = chars[random.nextInt(chars.length)];
        return "%d %c %d".formatted(num1, operator, num2);
    }

    public String getCorrectAnswer(String question) {
        String[] parts = question.split(" ");
        int num1 = Integer.parseInt(parts[0]);
        int num2 = Integer.parseInt(parts[2]);

        int result =
                switch (parts[1]) {
                    case "+" -> num1 + num2;
                    case "-" -> num1 - num2;
                    case "*" -> num1 * num2;
                    default -> throw new IllegalStateException("Unknown operator");
                };

        return Integer.toString(result);
    }
}

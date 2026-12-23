package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;

public class Calc {
    public static String getRules() {
        return "What is the result of the expression?";
    }

    public static String[][] playGame() {
        Random random = new Random();
        String[][] gameRounds = new String[Engine.ROUNDS_COUNT][2];
        char[] chars = {'-', '+', '*'};

        for (int i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int num1 = random.nextInt(100);
            int num2 = random.nextInt(100);
            char operator = chars[random.nextInt(chars.length)];
            int result = getCorrectAnswer(num1, num2, operator);

            gameRounds[i][0] = "%d %c %d".formatted(num1, operator, num2);
            gameRounds[i][1] = Integer.toString(result);
        }

        return gameRounds;
    }

    public static int getCorrectAnswer(int num1, int num2, char operator) {

        return switch (operator) {
            case '+' -> num1 + num2;
            case '-' -> num1 - num2;
            case '*' -> num1 * num2;
            default -> throw new IllegalStateException("Unknown operator");
        };
    }
}

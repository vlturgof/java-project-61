package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;

public class Gcd {
    public static String getRules() {
        return "Find the greatest common divisor of given numbers.";
    }

    public static String[][] playGame() {
        Random random = new Random();
        String[][] gameRounds = new String[Engine.ROUNDS_COUNT][2];

        for (int i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int num1 = random.nextInt(100);
            int num2 = random.nextInt(100);
            String nums = "%d %d".formatted(num1, num2);

            gameRounds[i][0] = nums;
            gameRounds[i][1] = getCorrectAnswer(num1, num2);
        }

        return gameRounds;
    }

    public static String getCorrectAnswer(int num1, int num2) {
        while (num2 != 0) {
            int temp = num2;
            num2 = num1 % num2;
            num1 = temp;
        }

        return Integer.toString(num1);
    }
}

package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;

public class Even {
    public static boolean isEven(int num) {
        return num % 2 == 0;
    }

    public static String getRules() {
        return "Answer 'yes' if the number is even, otherwise answer 'no'.";
    }

    public static String[][] playGame() {
        Random random = new Random();
        String[][] gameRounds = new String[Engine.ROUNDS_COUNT][2];

        for (int i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int num = random.nextInt(100);

            gameRounds[i][0] = Integer.toString(num);
            gameRounds[i][1] = getCorrectAnswer(Integer.toString(num));
        }

        return gameRounds;
    }

    public static String getCorrectAnswer(String question) {
        if (isEven(Integer.parseInt(question))) {
            return "yes";
        }
        return "no";
    }
}

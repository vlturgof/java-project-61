package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;

public class Progression {
    public static int position;
    public static int interval;
    public static String correctAnswer;

    public static String getRules() {
        return "What number is missing in the progression?";
    }

    public static String[][] playGame() {
        String[][] gameRounds = new String[Engine.ROUNDS_COUNT][2];

        for (int i = 0; i < Engine.ROUNDS_COUNT; i++) {
            gameRounds[i][0] = generateProgression();
            gameRounds[i][1] = correctAnswer;
        }

        return gameRounds;
    }

    public static String generateProgression() {
        Random random = new Random();
        position = random.nextInt(9 - 1) + 1;
        interval = random.nextInt(10 - 1) + 1;
        String[] progression = new String[10];
        progression[0] = Integer.toString(random.nextInt(100));
        for (int i = 1; i < 10; i++) {
            int newValue = Integer.parseInt(progression[i - 1]) + interval;
            progression[i] = Integer.toString(newValue);
        }

        correctAnswer = progression[position];
        progression[position] = "..";

        return String.join(" ", progression);
    }
}

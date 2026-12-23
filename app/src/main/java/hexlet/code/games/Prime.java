package hexlet.code.games;

import hexlet.code.Engine;
import java.util.Random;

public class Prime {
    public static String getRules() {
        return "Answer 'yes' if given number is prime. Otherwise answer 'no'.";
    }

    public static String[][] playGame() {
        Random random = new Random();
        String[][] gameRounds = new String[Engine.ROUNDS_COUNT][2];

        for (int i = 0; i < Engine.ROUNDS_COUNT; i++) {
            int num = random.nextInt(100);
            gameRounds[i][0] = Integer.toString(num);
            gameRounds[i][1] = getCorrectAnswer(num);
        }

        return gameRounds;
    }

    public static String getCorrectAnswer(int num) {
        return (isPrime(num)) ? "yes" : "no";
    }

    public static boolean isPrime(int num) {
        if (num < 2) {
            return false;
        } else if (num == 2) {
            return true;
        } else if (num % 2 == 0) {
            return false;
        } else {
            int end = (int) Math.sqrt(num);
            for (int i = 3; i <= end; i += 2) {
                if (num % i == 0) {
                    return false;
                }
            }
        }
        return true;
    }
}

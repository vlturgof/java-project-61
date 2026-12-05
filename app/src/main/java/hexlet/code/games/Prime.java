package hexlet.code.games;

import hexlet.code.Game;
import java.util.Random;

public class Prime implements Game {
    public String getRules() {
        return "Answer 'yes' if given number is prime. Otherwise answer 'no'.";
    }

    public String getQuestion() {
        Random random = new Random();
        int num = random.nextInt(100);
        return Integer.toString(num);
    }

    public String getCorrectAnswer(String question) {
        return (isPrime(Integer.parseInt(question))) ? "yes" : "no";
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

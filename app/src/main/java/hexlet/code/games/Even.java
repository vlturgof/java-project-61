package hexlet.code.games;

import hexlet.code.Game;
import java.util.Random;

public class Even implements Game {
    public static boolean isEven(int num) {
        return num % 2 == 0;
    }

    @Override
    public String getRules() {
        return "Answer 'yes' if the number is even, otherwise answer 'no'.";
    }

    @Override
    public String getQuestion() {
        Random random = new Random();
        return Integer.toString(random.nextInt(100));
    }

    @Override
    public String getCorrectAnswer(String question) {
        if (isEven(Integer.parseInt(question))) {
            return "yes";
        }
        return "no";
    }
}

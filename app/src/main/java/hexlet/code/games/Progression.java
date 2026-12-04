package hexlet.code.games;

import hexlet.code.Game;
import java.util.Arrays;
import java.util.Random;

public class Progression implements Game {
    public int position;
    public int interval;
    public String correctAnswer;

    @Override
    public String getRules() {
        return "What number is missing in the progression?";
    }

    @Override
    public String getQuestion() {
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
        String strProgression = Arrays.toString(progression);

        return strProgression.substring(1, strProgression.length() - 1);
    }

    @Override
    public String getCorrectAnswer(String question) {
        return correctAnswer;
    }
}

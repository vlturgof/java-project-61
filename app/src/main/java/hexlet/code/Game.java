package hexlet.code;

public interface Game {
    String getRules();

    String getQuestion();

    String getCorrectAnswer(String question);
}

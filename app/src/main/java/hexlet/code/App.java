package hexlet.code;

import hexlet.code.games.Calc;
import hexlet.code.games.Even;
import hexlet.code.games.Gcd;
import hexlet.code.games.Prime;
import hexlet.code.games.Progression;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        System.out.print(
                """
                Please enter the game number and press Enter.
                1 - Greet
                2 - Even
                3 - Calc
                4 - GCD
                5 - Progression
                6 - Prime
                0 - Exit
                Your choice: \
                """);

        int choice = Integer.parseInt(reader.nextLine());

        switch (choice) {
            case 0:
                break;

            case 1:
                Cli.greeting();
                break;

            case 2:
                Engine.run(new Even(), reader);
                break;

            case 3:
                Engine.run(new Calc(), reader);
                break;

            case 4:
                Engine.run(new Gcd(), reader);
                break;

            case 5:
                Engine.run(new Progression(), reader);
                break;

            case 6:
                Engine.run(new Prime(), reader);
                break;
        }
    }
}

package hexlet.code;

import hexlet.code.games.Calc;
import hexlet.code.games.Even;
import hexlet.code.games.Gcd;
import hexlet.code.games.Prime;
import hexlet.code.games.Progression;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class App {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Please enter the game number and press Enter.");
        System.out.println("1 - Greet");
        System.out.println("2 - Even");
        System.out.println("3 - Calc");
        System.out.println("4 - GCD");
        System.out.println("5 - Progression");
        System.out.println("6 - Prime");
        System.out.println("0 - Exit");
        System.out.print("Your choice: ");
        System.out.flush();
        int choice = Integer.parseInt(reader.readLine());

        switch (choice) {
            case 0:
                break;

            case 1:
                Engine.greeting(reader);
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

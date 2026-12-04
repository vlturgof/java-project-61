package hexlet.code;

import hexlet.code.games.Calc;
import hexlet.code.games.Even;
import hexlet.code.games.Gcd;
import hexlet.code.games.Prime;
import hexlet.code.games.Progression;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter the game number and press Enter.");
        System.out.println("1 - Greet");
        System.out.println("2 - Even");
        System.out.println("3 - Calc");
        System.out.println("4 - GCD");
        System.out.println("5 - Progression");
        System.out.println("6 - Prime");
        System.out.println("0 - Exit");
        System.out.print("Your choice: ");
        int choice = input.nextInt();
        input.nextLine();

        switch (choice) {
            case 0:
                break;

            case 1:
                Engine.greeting(input);
                break;

            case 2:
                Engine.run(new Even(), input);
                break;

            case 3:
                Engine.run(new Calc(), input);
                break;

            case 4:
                Engine.run(new Gcd(), input);
                break;

            case 5:
                Engine.run(new Progression(), input);
                break;

            case 6:
                Engine.run(new Prime(), input);
                break;
        }
    }
}

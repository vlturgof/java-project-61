package hexlet.code;

import java.util.Scanner;

public class Cli {
    public static void greeting() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to the Brain Games!");
        System.out.print("May I have your name? ");
        String userName = input.nextLine();
        System.out.println("Hello, %s!".formatted(userName));
    }
}

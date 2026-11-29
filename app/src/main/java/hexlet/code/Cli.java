package hexlet.code;

import java.util.Scanner;

public class Cli {
    public static String getUserName() {
        Scanner input = new Scanner(System.in);
        System.out.println("\nWelcome to the Brain Games!");
        System.out.print("May I have your name? ");
        String userName = input.nextLine();
        System.out.println("Hello, %s!".formatted(userName));
        return userName;
    }
}

package hexlet.code;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter the game number and press Enter.");
        System.out.println("1 - Greet");
        System.out.println("2 - Even");
        System.out.println("0 - Exit");
        System.out.print("Your choice: ");
        int choice = input.nextInt();

        switch (choice) {
            case 0:
                break;

            case 1:
                String userName = Cli.getUserName();
                break;

            case 2:
                Even.startEvenGame();
                break;
        }
    }
}

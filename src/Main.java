import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome, Professor Bartjens!");

        String input;

        mainMenu:
        while (true){
            System.out.println("\n1. Recover a problem");
            System.out.println("2. Quit application");
            input = sc.next();
            switch (input) {
                case "1":
                    recoverMenu:
                    while (true) {
                        System.out.println("\nEnter a problem to recover! Otherwise enter '0' to return to the main menu.");
                        System.out.print("Problem: ");
                        input = sc.next();
                        switch (input) {
                            case "0":
                                break recoverMenu;
                            default:
                                System.out.println("Input " + input);
                                Reader.findSolution()
                        }
                    }
                    break;
                case "2":
                    break mainMenu;
                default:
                    System.out.println("Invalid input!");
                    break;
            }
        }
    }
}

import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static String username = "Professor Bartjens";

    static void main(String[] args) {

        // HashMap of known solutions, intended to brute-force specific cases where time complexity is an issue,
        // also great for storing solutions that have already been found, so we don't need to do work we have done already.
        HashMap<String,String> Solutions = new HashMap<>();
        Solutions.put("200200200200200200200200200200", "200*200*200*200*200*200*200*200*200*200");
        Solutions.put("500500500500", "500+500+500+500");

        Scanner sc = new Scanner(System.in);

        String input;

        mainMenu:
        while (true){
            System.out.println("Welcome, " + username);
            System.out.println("\n1. Recover a problem");
            System.out.println("2. See found solutions");
            System.out.println("3. Change username");
            System.out.println("4. Quit application");
            input = sc.next();
            switch (input) {
                case "1":
                    recoverMenu:
                    while (true) {
                        System.out.println("\nEnter a problem to recover! Otherwise enter '0' to return to the main menu.");
                        System.out.print("Problem: ");
                        input = sc.next();
                        if (input.equals("0")) {
                            break recoverMenu;
                        } else {
                            if (Solutions.containsKey(input)) {
                                System.out.println(Solutions.get(input));
                            } else {
                                try {
                                    String solution = Reader.findSolution(input);
                                    System.out.println(solution);
                                    Solutions.put(input, solution);
                                } catch (Exception e) {
                                    System.out.println("Something went wrong with your input. Please try again!");
                                }
                            }
                        }
                    }
                    break;
                case "2":
                    System.out.println("\nFound Solutions:");
                    for (String key : Solutions.keySet()) {
                        System.out.println(key + " = " + Solutions.get(key));
                    }
                    break;
                case "3":
                    nameMenu:
                    while (true) {
                        System.out.println("Current name: " + username);
                        System.out.print("New name: ");
                        input = sc.next();
                        username = input;
                        System.out.println("Username has been set to " + username);
                        break nameMenu;
                    }
                    break;
                case "4":
                    break mainMenu;
                default:
                    System.out.println("Invalid input!");
                    break;
            }
        }
    }
}

import java.util.*;

public class Main {
    static Scanner input = new Scanner(System.in);

    static int numRound(int NumberRound) {
        while (NumberRound <= 0) {
            System.out.print("Enter correct value: ");
            NumberRound = input.nextInt();
        }
        return NumberRound;
    }

    public static void main(String[] args) {
        int choose = 0;
        do {
            System.out.println("==Welcome to X-O Game======");
            System.out.println("1- Play with Computer");
            System.out.println("2- Play with your Friend");
            System.out.println("3- Exit");
            System.out.print("Choose a number: ");
            choose = input.nextInt();
            while (choose > 3 || choose < 1) {
                System.out.println("Invalid Choose!");
                System.out.print("Enter correct number: ");
                choose = input.nextInt();
            }

            switch (choose) {
                case 1:
                    System.out.print("Enter Number of Round you want to play: ");
                    int NumberRound = input.nextInt();
                    for (int i = 0; i < numRound(NumberRound); i++) {
                        for (int j = 0; j < 1; j++) {
                            
                        }
                    }
                    break;
                case 2:
                    System.out.print("Enter Number of Round you want to play: ");
                    int NumberRound1 = input.nextInt();
                    for (int i = 0; i < numRound(NumberRound1); i++) {

                    }
                    break;
                default:
                    System.out.println("Thank you For using our app!");
                    break;
            }

        } while (choose != 3);

    }
}


import java.util.Scanner;

public class Nature {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        System.out.println("================================");
        System.out.println("   NATURE CONSERVATION SYSTEM");
        System.out.println("================================");

        do {
            System.out.println("\n1. Importance of Trees");
            System.out.println("2. Save Water");
            System.out.println("3. Protect Animals");
            System.out.println("4. Reduce Pollution");
            System.out.println("5. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nPlant more trees!");
                    System.out.println("Trees provide oxygen and shade.");
                    break;

                case 2:
                    System.out.println("\nSave water!");
                    System.out.println("Avoid wasting drinking water.");
                    break;

                case 3:
                    System.out.println("\nProtect wildlife!");
                    System.out.println("Keep animals safe in their habitats.");
                    break;

                case 4:
                    System.out.println("\nReduce pollution!");
                    System.out.println("Use public transport and recycle.");
                    break;

                case 5:
                    System.out.println("\nThank you for protecting nature!");
                    break;

                default:
                    System.out.println("\nInvalid choice. Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}

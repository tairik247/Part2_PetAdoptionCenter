import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AdoptionCenter center = new AdoptionCenter(10);

        center.addPet(new Dog("Buddy", 3, "Labrador"));
        center.addPet(new Cat("Mittens", 2, true));
        center.addPet(new Bird("Kiwi", 1, "Green"));

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Pet Adoption Center ---");
            System.out.println("1. Show Available Pets");
            System.out.println("2. Adopt a Pet");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    center.showAvailablePets();
                    break;
                case 2:
                    System.out.print("Enter pet name to adopt: ");
                    String name = scanner.nextLine();
                    if (center.adoptPet(name)) {
                        System.out.println(name + " has been adopted!");
                    } else {
                        System.out.println("Pet not found or already adopted.");
                    }
                    break;
                case 3:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
        scanner.close();
    }
}

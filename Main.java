import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        System.out.println("Welcome to CipherBreaker!");

        while (choice != 4) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Encrypt Message");
            System.out.println("2. Decrypt Message");
            System.out.println("3. Break Caesar Cipher");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Encryption selected.");
                    break;
                case 2:
                    System.out.println("Decryption selected.");
                    break;
                case 3:
                    System.out.println("Cipher breaking selected.");
                    break;
                case 4:
                    System.out.println("Exiting CipherBreaker.");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
    }
}
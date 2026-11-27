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

            choice = readInt(scanner, "Enter your choice: ");

            switch (choice) {
                case 1:
                    String message = readMessage(scanner, "Enter message: ");

                    int shift = readInt(scanner, "Enter shift: ");

                    String encrypted = CaesarCipher.encrypt(message, shift);

                    System.out.println("Encrypted message: " + encrypted);
                    break;

                case 2:
                    String encryptedMessage = readMessage(
                            scanner, "Enter encrypted message: ");

                    int decryptShift = readInt(scanner, "Enter shift: ");

                    String decrypted = CaesarCipher.decrypt(
                            encryptedMessage, decryptShift);

                    System.out.println("Decrypted message: " + decrypted);
                    break;

                case 3:
                    String cipherText = readMessage(
                            scanner, "Enter encrypted message: ");

                    String[] results = CipherSolver.solve(cipherText);

                    System.out.println("\nPossible decryptions:");

                    for (int i = 0; i < results.length; i++) {
                        System.out.println("Shift " + i + ": " + results[i]);
                    }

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

    public static int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);

        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter an integer.");
            scanner.nextLine();
            System.out.print(prompt);
        }

        int number = scanner.nextInt();
        scanner.nextLine();

        return number;
    }

    public static String readMessage(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String message = scanner.nextLine();

        while (message.trim().isEmpty()) {
            System.out.println("Message cannot be empty.");
            System.out.print(prompt);
            message = scanner.nextLine();
        }

        return message;
    }
}
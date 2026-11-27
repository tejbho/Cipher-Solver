import java.util.Scanner;

/**
 * Main class for the CipherBreaker application.
 * Displays the menu, collects user input, and calls
 * the appropriate cipher methods.
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        System.out.println("Welcome to CipherBreaker!");

        // Continue displaying the menu until the user chooses to exit.
        while (choice != 4) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Encrypt Message");
            System.out.println("2. Decrypt Message");
            System.out.println("3. Break Caesar Cipher");
            System.out.println("4. Exit");

            // Read and validate the user's menu choice.
            choice = readInt(scanner, "Enter your choice: ");

            switch (choice) {
                case 1:
                    // Collect the plaintext message and encryption shift.
                    String message = readMessage(
                            scanner, "Enter message: ");

                    int shift = readInt(scanner, "Enter shift: ");

                    // Encrypt the message and display the result.
                    String encrypted = CaesarCipher.encrypt(
                            message, shift);

                    System.out.println("Encrypted message: " + encrypted);
                    break;

                case 2:
                    // Collect the encrypted message and decryption shift.
                    String encryptedMessage = readMessage(
                            scanner, "Enter encrypted message: ");

                    int decryptShift = readInt(scanner, "Enter shift: ");

                    // Decrypt the message using the specified shift.
                    String decrypted = CaesarCipher.decrypt(
                            encryptedMessage, decryptShift);

                    System.out.println("Decrypted message: " + decrypted);
                    break;

                case 3:
                    // Collect an encrypted message with an unknown shift.
                    String cipherText = readMessage(
                            scanner, "Enter encrypted message: ");

                    // Generate all 26 possible decryptions.
                    String[] results = CipherSolver.solve(cipherText);

                    System.out.println("\nPossible decryptions:");

                    // Display each possible decryption and its shift.
                    for (int i = 0; i < results.length; i++) {
                        System.out.println("Shift " + i + ": " + results[i]);
                    }

                    break;

                case 4:
                    // Exit the application.
                    System.out.println("Exiting CipherBreaker.");
                    break;

                default:
                    // Handle numerical choices outside the menu range.
                    System.out.println("Invalid choice. Try again.");
            }
        }

        // Release the scanner's resources.
        scanner.close();
    }

    /**
     * Prompts the user until a valid integer is entered.
     *
     * @param scanner the Scanner used to read user input
     * @param prompt the message displayed to the user
     * @return the validated integer
     */
    public static int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);

        // Reject input that cannot be interpreted as an integer.
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter an integer.");

            // Discard the invalid input.
            scanner.nextLine();

            System.out.print(prompt);
        }

        int number = scanner.nextInt();

        // Consume the remaining newline character.
        scanner.nextLine();

        return number;
    }

    /**
     * Prompts the user until a non-empty message is entered.
     *
     * @param scanner the Scanner used to read user input
     * @param prompt the message displayed to the user
     * @return the validated message
     */
    public static String readMessage(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String message = scanner.nextLine();

        // Reject empty messages and messages containing only whitespace.
        while (message.trim().isEmpty()) {
            System.out.println("Message cannot be empty.");
            System.out.print(prompt);
            message = scanner.nextLine();
        }

        return message;
    }
}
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
                    System.out.print("Enter message: ");
                    String message = scanner.nextLine();

                    System.out.print("Enter shift: ");
                    int shift = scanner.nextInt();
                    scanner.nextLine();

                    String encrypted = CaesarCipher.encrypt(message, shift);

                    System.out.println("Encrypted message: " + encrypted);
                    break;

                case 2:
                    System.out.print("Enter encrypted message: ");
                    String encryptedMessage = scanner.nextLine();

                    System.out.print("Enter shift: ");
                    int decryptShift = scanner.nextInt();
                    scanner.nextLine();

                    String decrypted = CaesarCipher.decrypt(
                            encryptedMessage, decryptShift);

                    System.out.println("Decrypted message: " + decrypted);
                    break;

                case 3:
                    System.out.print("Enter encrypted message: ");
                    String cipherText = scanner.nextLine();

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
}
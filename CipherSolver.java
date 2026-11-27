/**
 * Breaks Caesar cipher messages using a brute-force approach.
 * Generates all 26 possible decryptions of an encrypted message.
 */
public class CipherSolver {

    /**
     * Attempts every possible Caesar cipher shift.
     *
     * @param text the encrypted message with an unknown shift
     * @return an array containing all 26 possible decryptions,
     *         where each index represents its corresponding shift
     */
    public static String[] solve(String text) {

        // Allocate an array to store all possible decryptions.
        String[] results = new String[26];

        // Iterate through every possible shift from 0 to 25.
        for (int shift = 0; shift < 26; shift++) {

            // Decrypt the message using the current shift
            // and store the result at the corresponding index.
            results[shift] = CaesarCipher.decrypt(text, shift);
        }

        // Return all possible plaintext messages.
        return results;
    }
}
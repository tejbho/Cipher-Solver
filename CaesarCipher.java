/**
 * Provides methods for encrypting and decrypting messages
 * using the Caesar cipher algorithm.
 *
 * Preserves letter capitalization, spaces, numbers,
 * and punctuation.
 */
public class CaesarCipher {

    /**
     * Encrypts a message by shifting each letter forward
     * by the specified number of positions.
     *
     * @param text the original plaintext message
     * @param shift the number of positions to shift each letter
     * @return the encrypted message
     */
    public static String encrypt(String text, int shift) {
        String result = "";

        // Normalize the shift to a value between 0 and 25.
        // This also handles negative and large shift values.
        shift = Math.floorMod(shift, 26);

        // Iterate through every character in the message.
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (c >= 'A' && c <= 'Z') {
                // Shift uppercase letters while preserving capitalization.
                // Modulo 26 allows the alphabet to wrap around.
                c = (char) ('A' + (c - 'A' + shift) % 26);

            } else if (c >= 'a' && c <= 'z') {
                // Apply the same algorithm to lowercase letters.
                c = (char) ('a' + (c - 'a' + shift) % 26);
            }

            // Non-alphabetic characters remain unchanged.
            // Append the resulting character to the encrypted message.
            result += c;
        }

        return result;
    }

    /**
     * Decrypts a Caesar cipher message using a known shift.
     *
     * @param text the encrypted message
     * @param shift the original encryption shift
     * @return the decrypted plaintext message
     */
    public static String decrypt(String text, int shift) {
        // Reverse the original shift by calculating its equivalent
        // forward rotation and reusing the encryption method.
        return encrypt(text, 26 - Math.floorMod(shift, 26));
    }
}
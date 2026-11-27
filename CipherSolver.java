public class CipherSolver {

    public static String[] solve(String text) {
        String[] results = new String[26];

        for (int shift = 0; shift < 26; shift++) {
            results[shift] = CaesarCipher.decrypt(text, shift);
        }

        return results;
    }
}
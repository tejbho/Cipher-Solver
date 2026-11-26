public class CaesarCipher {

    public static String encrypt(String text, int shift) {
        String result = "";
        shift = Math.floorMod(shift, 26);

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (c >= 'A' && c <= 'Z') {
                c = (char) ('A' + (c - 'A' + shift) % 26);
            } else if (c >= 'a' && c <= 'z') {
                c = (char) ('a' + (c - 'a' + shift) % 26);
            }

            result += c;
        }

        return result;
    }

    public static String decrypt(String text, int shift) {
        return encrypt(text, 26 - Math.floorMod(shift, 26));
    }
}
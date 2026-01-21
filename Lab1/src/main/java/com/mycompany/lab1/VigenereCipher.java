package com.mycompany.lab1;

public class VigenereCipher {
    
    // The lab requires the key to be "TMU"
    private static final String KEY = "TMU";

    public static String encrypt(String text) {
        StringBuilder res = new StringBuilder();
        text = text.toUpperCase();
        String key = KEY.toUpperCase();
        
        for (int i = 0, j = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c < 'A' || c > 'Z') {
                res.append(c); // Keep punctuation/spaces as is
                continue;
            }
            // E = (P + K) % 26
            res.append((char) ((c + key.charAt(j) - 2 * 'A') % 26 + 'A'));
            j = (j + 1) % key.length();
        }
        return res.toString();
    }

    public static String decrypt(String text) {
        StringBuilder res = new StringBuilder();
        text = text.toUpperCase();
        String key = KEY.toUpperCase();

        for (int i = 0, j = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c < 'A' || c > 'Z') {
                res.append(c);
                continue;
            }
            // D = (E - K + 26) % 26
            res.append((char) ((c - key.charAt(j) + 26) % 26 + 'A'));
            j = (j + 1) % key.length();
        }
        return res.toString();
    }
}
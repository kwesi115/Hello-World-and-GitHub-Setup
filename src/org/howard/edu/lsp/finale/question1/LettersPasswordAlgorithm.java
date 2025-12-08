package org.howard.edu.lsp.finale.question1;

import java.security.SecureRandom;

/**
 * Password generator that produces letters only (A–Z, a–z).
 */
public class LettersPasswordAlgorithm implements PasswordAlgorithm {
    private final SecureRandom random = new SecureRandom();
    private static final char[] LETTERS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz"
                    .toCharArray();

    @Override
    public String generate(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int idx = random.nextInt(LETTERS.length);
            sb.append(LETTERS[idx]);
        }
        return sb.toString();
    }
}
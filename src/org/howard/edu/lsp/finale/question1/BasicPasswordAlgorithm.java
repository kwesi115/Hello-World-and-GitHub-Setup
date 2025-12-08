package org.howard.edu.lsp.finale.question1;

import java.util.Random;

/**
 * Basic password generator: digits only (0–9) using {@link java.util.Random}.
 */
public class BasicPasswordAlgorithm implements PasswordAlgorithm {
    private final Random random = new Random();
    private static final char[] DIGITS = "0123456789".toCharArray();

    @Override
    public String generate(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int idx = random.nextInt(DIGITS.length);
            sb.append(DIGITS[idx]);
        }
        return sb.toString();
    }
}

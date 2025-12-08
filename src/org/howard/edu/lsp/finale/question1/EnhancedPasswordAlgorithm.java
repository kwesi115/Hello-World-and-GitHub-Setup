package org.howard.edu.lsp.finale.question1;

import java.security.SecureRandom;

/**
 * Enhanced password generator: letters (A–Z, a–z) and digits (0–9)
 * using {@link java.security.SecureRandom}.
 */
public class EnhancedPasswordAlgorithm implements PasswordAlgorithm {
    private final SecureRandom random = new SecureRandom();
    private static final char[] CHARS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789"
                    .toCharArray();

    @Override
    public String generate(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int idx = random.nextInt(CHARS.length);
            sb.append(CHARS[idx]);
        }
        return sb.toString();
    }
}

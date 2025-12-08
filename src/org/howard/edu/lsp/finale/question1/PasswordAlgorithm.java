package org.howard.edu.lsp.finale.question1;

/**
 * Strategy interface for password generation algorithms.
 */
public interface PasswordAlgorithm {
    /**
     * Generate a password of the requested length.
     *
     * @param length number of characters
     * @return generated password (may be empty if length is 0)
     */
    String generate(int length);
}

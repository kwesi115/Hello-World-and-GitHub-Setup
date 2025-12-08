package org.howard.edu.lsp.finale.question1;

/**
 * Service class for generating passwords using pluggable algorithms.
 * <p>
 * This class is a Singleton: there is exactly one shared instance,
 * accessed via {@link #getInstance()}. It also uses the Strategy
 * pattern: password generation behavior can be changed at runtime
 * by selecting different {@link PasswordAlgorithm} implementations.
 */
public class PasswordGeneratorService {

    /** Singleton instance. */
    private static final PasswordGeneratorService INSTANCE =
            new PasswordGeneratorService();

    /** Currently selected generation strategy (may be null). */
    private PasswordAlgorithm algorithm;

    /**
     * Private constructor to enforce Singleton pattern.
     */
    private PasswordGeneratorService() {
    }

    /**
     * Returns the single shared instance of this service.
     *
     * @return global {@code PasswordGeneratorService} instance
     */
    public static PasswordGeneratorService getInstance() {
        return INSTANCE;
    }

    /**
     * Selects the password generation algorithm by name.
     * Supported names (case-insensitive): "basic", "enhanced", "letters".
     *
     * @param name algorithm name
     * @throws IllegalArgumentException if the name is unknown or null/empty
     */
    public void setAlgorithm(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Algorithm name must be provided");
        }
        String lower = name.toLowerCase();
        switch (lower) {
            case "basic":
                this.algorithm = new BasicPasswordAlgorithm();
                break;
            case "enhanced":
                this.algorithm = new EnhancedPasswordAlgorithm();
                break;
            case "letters":
                this.algorithm = new LettersPasswordAlgorithm();
                break;
            default:
                throw new IllegalArgumentException("Unknown algorithm: " + name);
        }
    }

    /**
     * Generates a password of the requested length using the currently
     * selected algorithm.
     *
     * @param length number of characters to generate
     * @return generated password (may be empty if length &lt;= 0)
     * @throws IllegalStateException if no algorithm has been selected
     */
    public String generatePassword(int length) {
        if (algorithm == null) {
            throw new IllegalStateException("Password algorithm has not been set");
        }
        if (length <= 0) {
            return "";
        }
        return algorithm.generate(length);
    }

    /**
     * Package-private helper to clear the current algorithm.
     * Used by tests to force the "not configured" state.
     */
    void clearAlgorithm() {
        this.algorithm = null;
    }

    /*
     * Design rationale:
     *
     * - Singleton: The service represents a single logical password generator
     *   for the application. Using one shared instance simplifies configuration
     *   and ensures all callers see the same selected algorithm.
     *
     * - Strategy: Different password-generation rules (basic, enhanced, letters)
     *   are modeled as separate Strategy objects implementing PasswordAlgorithm.
     *   The service can switch strategies at runtime via setAlgorithm, and new
     *   algorithms can be added later without changing client code.
     */
}

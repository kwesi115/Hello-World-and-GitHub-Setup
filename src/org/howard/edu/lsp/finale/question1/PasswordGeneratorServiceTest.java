package org.howard.edu.lsp.finale.question1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * JUnit 5 tests for {@link PasswordGeneratorService}.
 */
public class PasswordGeneratorServiceTest {

    @Test
    void checkInstanceNotNull() {
        PasswordGeneratorService service = PasswordGeneratorService.getInstance();
        assertNotNull(service);
    }

    @Test
    void checkSingleInstanceBehavior() {
        PasswordGeneratorService first = PasswordGeneratorService.getInstance();
        PasswordGeneratorService second = PasswordGeneratorService.getInstance();
        assertSame(first, second);
    }

    @Test
    void generateWithoutSettingAlgorithmThrowsException() {
        PasswordGeneratorService service = PasswordGeneratorService.getInstance();
        service.clearAlgorithm(); // force "no algorithm" state
        assertThrows(IllegalStateException.class,
                () -> service.generatePassword(8));
    }

    @Test
    void basicAlgorithmGeneratesCorrectLengthAndDigitsOnly() {
        PasswordGeneratorService service = PasswordGeneratorService.getInstance();
        service.setAlgorithm("basic");
        String pwd = service.generatePassword(10);
        assertEquals(10, pwd.length());
        assertTrue(pwd.matches("[0-9]+"),
                "basic algorithm should generate digits only");
    }

    @Test
    void enhancedAlgorithmGeneratesCorrectCharactersAndLength() {
        PasswordGeneratorService service = PasswordGeneratorService.getInstance();
        service.setAlgorithm("enhanced");
        String pwd = service.generatePassword(12);
        assertEquals(12, pwd.length());
        assertTrue(pwd.matches("[A-Za-z0-9]+"),
                "enhanced algorithm should generate letters and digits only");
    }

    @Test
    void lettersAlgorithmGeneratesLettersOnly() {
        PasswordGeneratorService service = PasswordGeneratorService.getInstance();
        service.setAlgorithm("letters");
        String pwd = service.generatePassword(8);
        assertEquals(8, pwd.length());
        assertTrue(pwd.matches("[A-Za-z]+"),
                "letters algorithm should generate letters only");
    }

    @Test
    void switchingAlgorithmsChangesBehavior() {
        PasswordGeneratorService service = PasswordGeneratorService.getInstance();

        service.setAlgorithm("basic");
        String basicPwd = service.generatePassword(6);

        service.setAlgorithm("letters");
        String lettersPwd = service.generatePassword(6);

        service.setAlgorithm("enhanced");
        String enhancedPwd = service.generatePassword(6);

        assertTrue(basicPwd.matches("[0-9]+"));
        assertTrue(lettersPwd.matches("[A-Za-z]+"));
        assertTrue(enhancedPwd.matches("[A-Za-z0-9]+"));
    }
}
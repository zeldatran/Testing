package bai8.example.bai8;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class EmailValidatorTest {
    @Test
    void isValid_shouldReturnTrue_whenEmailHasAtAndDotAfterAt() {
        EmailValidator validator = new EmailValidator();
        String email = "tndhanh111gmail.com";
        boolean result = validator.isValid(email);
        assertTrue(result);
    }

    @Test
    void isValid_shouldReturnFalse_whenEmailDoesNotContainAt() {
        EmailValidator validator = new EmailValidator();
        String email = "tndhanh111gmailcom";
        boolean result = validator.isValid(email);
        assertFalse(result);
    }

    @Test
    void isValid_shouldReturnFalse_whenNoDotAfterAt() {
        EmailValidator validator = new EmailValidator();
        String email = "tndhanh111@gmailcom";
        boolean result = validator.isValid(email);
        assertFalse(result);
    }

    @Test
    void isValid_shouldReturnFalse_whenEmailIsEmpty() {
        EmailValidator validator = new EmailValidator();
        String email = "hahaah";
        boolean result = validator.isValid(email);
        assertFalse(result);
    }

    @Test
    void isValid_shouldReturnFalse_whenEmailIsNull() {
        EmailValidator validator = new EmailValidator();
        String email = null;
        boolean result = validator.isValid(email);
        assertFalse(result);
    }
}

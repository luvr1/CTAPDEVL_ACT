package com.example.appdev_debugging;

import com.example.appdev_debugging.util.Validator;

import org.junit.Test;

import static org.junit.Assert.*;

public class ValidatorTest {

    @Test
    public void testPhilippineSchoolEmailValid() {
        assertNull(Validator.validateEmail("juan@school.ph"));
        assertNull(Validator.validateEmail("juan@up.edu.ph"));
        assertNull(Validator.validateEmail("juan@gov.ph"));
    }

    @Test
    public void testPasswordStrengthValidation() {
        // Weak passwords (missing letters or numbers) should be rejected
        assertNotNull(Validator.validateNewPassword("abcdefgh")); // no numbers
        assertNotNull(Validator.validateNewPassword("12345678")); // no letters
        assertNotNull(Validator.validateNewPassword("abc1234"));  // too short (< 8)

        // Valid password (at least 8 chars, has letters and numbers)
        assertNull(Validator.validateNewPassword("Password123"));
        assertNull(Validator.validateNewPassword("abcd1234"));
    }
}

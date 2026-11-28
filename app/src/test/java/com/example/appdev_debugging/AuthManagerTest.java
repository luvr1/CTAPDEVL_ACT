package com.example.appdev_debugging;

import com.example.appdev_debugging.auth.AuthManager;
import com.example.appdev_debugging.auth.AuthResult;
import com.example.appdev_debugging.data.InMemoryUserRepository;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class AuthManagerTest {

    private AuthManager authManager;

    @Before
    public void setUp() {
        authManager = new AuthManager(new InMemoryUserRepository());
    }

    @Test
    public void testDemoAccountLoginWithMixedCasePassword() {
        // Demo account uses Password123 (mixed case)
        authManager.register(ServiceLocator.DEMO_NAME, ServiceLocator.DEMO_EMAIL, ServiceLocator.DEMO_PASSWORD, ServiceLocator.DEMO_PASSWORD);
        AuthResult result = authManager.login(ServiceLocator.DEMO_EMAIL, ServiceLocator.DEMO_PASSWORD);
        assertTrue("Demo account login should succeed with mixed case password", result.isSuccess());
    }

    @Test
    public void testCaseInsensitiveEmailLoginAndRegistration() {
        String mixedEmail = "Juan.DelaCruz@Mail.com";
        String lowerEmail = "juan.delacruz@mail.com";
        String password = "Password123";

        // Register with mixed case email
        AuthResult regResult = authManager.register("Juan", mixedEmail, password, password);
        assertTrue("Registration should succeed", regResult.isSuccess());

        // Try registering same email with lowercase -> should fail (duplicate)
        AuthResult dupResult = authManager.register("Juan", lowerEmail, password, password);
        assertFalse("Duplicate email with different case should be rejected", dupResult.isSuccess());

        // Login with lowercase email -> should succeed
        AuthResult loginResult = authManager.login(lowerEmail, password);
        assertTrue("Login with lowercase email variant should succeed", loginResult.isSuccess());
    }
}

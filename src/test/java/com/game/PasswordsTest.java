package com.game;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class PasswordsTest {
    @Test void malformedHashFailsClosed() {
        assertFalse(Passwords.verify("abc","salt","xyz"));
        assertFalse(Passwords.verify("abc","salt",null));
    }
}

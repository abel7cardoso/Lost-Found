
package com.abel.lostandfound.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class AuthValidatorTest {

    @Test
    fun validEmailReturnsNull() {
        assertNull(AuthValidator.validateEmail("user@example.com"))
    }

    @Test
    fun emptyEmailReturnsError() {
        assertEquals(
            "Email cannot be empty",
            AuthValidator.validateEmail("")
        )
    }

    @Test
    fun emailWithoutAtSymbolReturnsError() {
        assertEquals(
            "Invalid email format",
            AuthValidator.validateEmail("userexample.com")
        )
    }

    @Test
    fun validEmailWithWhitespaceReturnsError() {
        assertEquals(
            "Email cannot be empty",
            AuthValidator.validateEmail("   ")
        )
    }

    @Test
    fun passwordShorterThanSixCharactersReturnsError() {
        assertEquals(
            "Password must be at least 6 characters",
            AuthValidator.validatePassword("12345")
        )
    }

    @Test
    fun passwordWithExactlySixCharactersReturnsNull() {
        assertNull(AuthValidator.validatePassword("123456"))
    }

    @Test
    fun differentPasswordsReturnError() {
        assertEquals(
            "Passwords do not match",
            AuthValidator.validatePasswordConfirmation("123456", "654321")
        )
    }

    @Test
    fun matchingPasswordsReturnNull() {
        assertNull(
            AuthValidator.validatePasswordConfirmation("123456", "123456")
        )
    }
}

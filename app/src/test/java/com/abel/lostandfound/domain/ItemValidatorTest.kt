
package com.abel.lostandfound.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.assertFalse
import org.junit.Test

class ItemValidatorTest {

    @Test
    fun validItemReturnsNoErrors() {
        val errors = ItemValidator.validate(
            "Lost phone",
            "Black phone lost near the library",
            "Library",
            "electronics",
            "lost"
        )

        assertTrue(errors.isEmpty())
    }

    @Test
    fun emptyTitleReturnsError() {
        val errors = ItemValidator.validate(
            "", "Description", "Library", "electronics", "lost"
        )

        assertEquals("Title cannot be empty.", errors["title"])
    }

    @Test
    fun titleWith80CharactersIsAccepted() {
        val errors = ItemValidator.validate(
            "A".repeat(80), "Description", "Library", "electronics", "lost"
        )

        assertFalse(errors.containsKey("title"))
    }

    @Test
    fun titleWith81CharactersReturnsError() {
        val errors = ItemValidator.validate(
            "A".repeat(81), "Description", "Library", "electronics", "lost"
        )

        assertEquals(
            "Title cannot exceed 80 characters.",
            errors["title"]
        )
    }

    @Test
    fun emptyDescriptionReturnsError() {
        val errors = ItemValidator.validate(
            "Lost phone", "", "Library", "electronics", "lost"
        )

        assertEquals("Description cannot be empty.", errors["description"])
    }

    @Test
    fun descriptionWith501CharactersReturnsError() {
        val errors = ItemValidator.validate(
            "Lost phone", "A".repeat(501), "Library", "electronics", "lost"
        )

        assertEquals(
            "Description cannot exceed 500 characters.",
            errors["description"]
        )
    }

    @Test
    fun emptyLocationReturnsError() {
        val errors = ItemValidator.validate(
            "Lost phone", "Description", "", "electronics", "lost"
        )

        assertEquals("Location cannot be empty.", errors["location"])
    }

    @Test
    fun emptyCategoryReturnsError() {
        val errors = ItemValidator.validate(
            "Lost phone", "Description", "Library", "", "lost"
        )

        assertEquals("Please select a category.", errors["categoryId"])
    }

    @Test
    fun invalidItemTypeReturnsError() {
        val errors = ItemValidator.validate(
            "Lost phone", "Description", "Library", "electronics", "unknown"
        )

        assertEquals("Please select Lost or Found.", errors["itemType"])
    }

    @Test
    fun titleAndDescriptionCannotBeIdentical() {
        val errors = ItemValidator.validate(
            "Lost phone", " lost phone ", "Library", "electronics", "lost"
        )

        assertEquals(
            "Description must provide more detail than the title.",
            errors["description"]
        )
    }
}

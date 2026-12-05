
package com.abel.lostandfound.domain

import com.abel.lostandfound.data.model.LostFoundItem
import org.junit.Assert.assertEquals
import org.junit.Test

class ItemListUtilsTest {

    private val items = listOf(
        LostFoundItem(title = "Lost Phone", location = "Library", itemType = "lost"),
        LostFoundItem(title = "Found Keys", location = "Station", itemType = "found"),
        LostFoundItem(title = "Lost Wallet", location = "Library", itemType = "lost")
    )

    @Test
    fun searchByTitleReturnsMatchingItems() {
        val result = ItemListUtils.searchItems(items, "phone")

        assertEquals(1, result.size)
        assertEquals("Lost Phone", result.first().title)
    }

    @Test
    fun searchByLocationReturnsMatchingItems() {
        val result = ItemListUtils.searchItems(items, "library")

        assertEquals(2, result.size)
    }

    @Test
    fun countLostAndFoundItemsReturnsCorrectValues() {
        assertEquals(2, ItemListUtils.countLostItems(items))
        assertEquals(1, ItemListUtils.countFoundItems(items))
    }
}

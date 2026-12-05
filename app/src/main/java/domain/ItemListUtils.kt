
package com.abel.lostandfound.domain

import com.abel.lostandfound.data.model.LostFoundItem

object ItemListUtils {

    fun searchItems(
        items: List<LostFoundItem>,
        query: String
    ): List<LostFoundItem> {
        return items.filter { item ->
            item.title.contains(query, ignoreCase = true) ||
                    item.location.contains(query, ignoreCase = true)
        }
    }

    fun countLostItems(items: List<LostFoundItem>): Int {
        return items.count {
            it.itemType.equals("lost", ignoreCase = true)
        }
    }

    fun countFoundItems(items: List<LostFoundItem>): Int {
        return items.count {
            it.itemType.equals("found", ignoreCase = true)
        }
    }
}

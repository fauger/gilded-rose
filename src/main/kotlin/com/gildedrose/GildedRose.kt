package com.gildedrose

class GildedRose(var items: List<Item>) {
    fun updateQuality() {
        items.forEach { item ->
            item.update()
        }
    }


}

private fun Item.update() {
    updateQuality(
        when (name) {
            "Aged Brie" -> 1
            "Backstage passes to a TAFKAL80ETC concert" -> when {
                sellIn < 6 -> 3
                sellIn < 11 -> 2
                else -> 1
            }
            "Sulfuras, Hand of Ragnaros" -> 0
            "Conjured Mana Cake" -> -2
            else -> -1
        }
    )

    sellIn -= when (name) {
        "Sulfuras, Hand of Ragnaros" -> 0
        else -> 1
    }

    if (expired())
        updateQuality(
            when (name) {
                "Aged Brie" -> 1
                "Backstage passes to a TAFKAL80ETC concert" -> -quality
                "Sulfuras, Hand of Ragnaros" -> 0
                "Conjured Mana Cake" -> -2
                else -> -1
            }
        )
}

private fun Item.expired(): Boolean = sellIn < 0

private fun Item.updateQuality(change: Int) {
    if (change != 0) {
        quality = (quality + change).coerceIn(0, 50)
    }
}



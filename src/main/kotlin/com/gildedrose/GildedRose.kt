package com.gildedrose

class GildedRose(var items: List<Item>) {
    fun update() {
        items.map { item -> item.updateSellIn().updateQuality() }
    }

}

private fun Item.updateSellIn(): Item = copy(sellIn = if (name == "Sulfuras, Hand of Ragnaros") 0 else 1)

private fun Item.updateQuality() : Item {
    copy(quality=
        updateQuality(
            when (name) {
                "Aged Brie" -> when {
                    expired() -> 2
                    else -> 1
                }

                "Backstage passes to a TAFKAL80ETC concert" -> {
                    when {
                        expired() -> -quality
                        sellIn < 5 -> 2
                        sellIn < 10 -> 2
                        else -> 1
                    }
                }

                else -> when {
                    expired() -> -2
                    else -> -1
                }
            }
        )
    )
}


private fun Item.expired(): Boolean = sellIn < 0

private fun Item.updateQuality(i: Int): Int = when (name) {
    "Sulfuras, Hand of Ragnaros" -> quality
    else -> (quality + i).coerceIn(0, 50)
}



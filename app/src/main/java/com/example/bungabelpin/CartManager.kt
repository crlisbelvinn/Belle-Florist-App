package com.example.bungabelpin

object CartManager {
    val items = mutableListOf<Flower>()

    fun addItem(flower: Flower) {
        items.add(flower)
    }

    fun clear() {
        items.clear()
    }
}

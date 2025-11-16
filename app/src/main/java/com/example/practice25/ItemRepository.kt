package com.example.practice25

import javax.inject.Inject

class ItemRepository @Inject constructor(private val dao: ItemDao) {

    val items = dao.getAll()

    suspend fun add(title: String, description: String) {
        dao.insert(Item(title = title, description = description))
    }

    suspend fun update(item: Item) {
        dao.update(item)
    }

    suspend fun delete(item: Item) {
        dao.delete(item)
    }
}
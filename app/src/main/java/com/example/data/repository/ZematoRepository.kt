package com.example.data.repository

import com.example.data.database.ZematoDao
import com.example.data.model.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull

class ZematoRepository(private val zematoDao: ZematoDao) {

    // --- RESTAURANT ACCESSORS ---
    fun getRestaurants(): List<Restaurant> {
        return MockData.items
    }

    fun getRestaurantById(id: String): Restaurant? {
        return MockData.items.find { it.id == id }
    }

    // --- CART ACTIONS ---
    fun getCartItems(): Flow<List<CartItem>> = zematoDao.getCartItems()

    suspend fun addToCart(menuItem: MenuItem, restaurantId: String, restaurantName: String) {
        val existing = zematoDao.getCartItemByDishId(menuItem.id)
        if (existing != null) {
            existing.quantity += 1
            zematoDao.updateCartItem(existing)
        } else {
            val newItem = CartItem(
                restaurantId = restaurantId,
                restaurantName = restaurantName,
                dishId = menuItem.id,
                dishName = menuItem.name,
                price = menuItem.price,
                quantity = 1,
                imageUrl = menuItem.imageUrl
            )
            zematoDao.insertCartItem(newItem)
        }
    }

    suspend fun removeFromCart(dishId: String) {
        val existing = zematoDao.getCartItemByDishId(dishId)
        if (existing != null) {
            if (existing.quantity > 1) {
                existing.quantity -= 1
                zematoDao.updateCartItem(existing)
            } else {
                zematoDao.deleteCartItem(existing)
            }
        }
    }

    suspend fun removeAllOfItem(dishId: String) {
        val existing = zematoDao.getCartItemByDishId(dishId)
        if (existing != null) {
            zematoDao.deleteCartItem(existing)
        }
    }

    suspend fun clearCart() = zematoDao.clearCart()

    // --- FAVORITES ACTIONS ---
    fun getFavoriteRestaurants(): Flow<List<FavoriteRestaurant>> = zematoDao.getFavoriteRestaurants()

    fun isFavorite(restaurantId: String): Flow<Boolean> = zematoDao.isFavorite(restaurantId)

    suspend fun toggleFavorite(restaurantId: String) {
        val favs = zematoDao.getFavoriteRestaurants().firstOrNull() ?: emptyList()
        val exists = favs.any { it.restaurantId == restaurantId }
        if (exists) {
            zematoDao.deleteFavorite(FavoriteRestaurant(restaurantId))
        } else {
            zematoDao.insertFavorite(FavoriteRestaurant(restaurantId))
        }
    }

    // --- BOOKING ACTIONS ---
    fun getBookings(): Flow<List<TableBooking>> = zematoDao.getTableBookings()

    suspend fun bookTable(
        restaurantId: String,
        restaurantName: String,
        bookingDate: String,
        bookingTime: String,
        guestsCount: Int,
        customerName: String,
        customerPhone: String
    ) {
        val booking = TableBooking(
            restaurantId = restaurantId,
            restaurantName = restaurantName,
            bookingDate = bookingDate,
            bookingTime = bookingTime,
            guestsCount = guestsCount,
            customerName = customerName,
            customerPhone = customerPhone
        )
        zematoDao.insertTableBooking(booking)
    }

    suspend fun cancelBooking(bookingId: Int) {
        zematoDao.cancelTableBooking(bookingId)
    }

    // --- ORDERS ACTIONS ---
    fun getOrders(): Flow<List<OrderRecord>> = zematoDao.getOrders()

    suspend fun createOrder(restaurantName: String, itemsSummary: String, totalAmount: Double) {
        val order = OrderRecord(
            restaurantName = restaurantName,
            itemsSummary = itemsSummary,
            totalAmount = totalAmount,
            status = "Preparing"
        )
        zematoDao.insertOrder(order)
        zematoDao.clearCart() // Clean cart after checkout!
    }
}

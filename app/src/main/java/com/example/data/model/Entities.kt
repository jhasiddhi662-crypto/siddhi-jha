package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "cart_items")
data class CartItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val restaurantId: String,
    val restaurantName: String,
    val dishId: String,
    val dishName: String,
    val price: Double,
    var quantity: Int,
    val imageUrl: String
)

@Entity(tableName = "favorite_restaurants")
data class FavoriteRestaurant(
    @PrimaryKey val restaurantId: String
)

@Entity(tableName = "table_bookings")
data class TableBooking(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val restaurantId: String,
    val restaurantName: String,
    val bookingDate: String,
    val bookingTime: String,
    val guestsCount: Int,
    val customerName: String,
    val customerPhone: String,
    val status: String = "Confirmed"
)

@Entity(tableName = "order_records")
data class OrderRecord(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val restaurantName: String,
    val itemsSummary: String,
    val totalAmount: Double,
    val timestamp: Long = System.currentTimeMillis(),
    val status: String = "Preparing"
)

// Standard Data Classes for In-Memory / Static Food Listings
data class Restaurant(
    val id: String,
    val name: String,
    val cuisines: List<String>,
    val averageCostForTwo: Int,
    val rating: Double,
    val reviewsCount: Int,
    val deliveryTimeMins: Int,
    val distanceKm: Double,
    val promoLabel: String? = null,
    val imageUrl: String,
    val menuItems: List<MenuItem>
) : Serializable

data class MenuItem(
    val id: String,
    val name: String,
    val category: String, // "Veg", "Non-Veg", "Dessert", "Beverage"
    val description: String,
    val price: Double,
    val rating: Double,
    val isBestSeller: Boolean = false,
    val imageUrl: String
) : Serializable

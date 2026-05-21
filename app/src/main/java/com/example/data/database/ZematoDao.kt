package com.example.data.database

import androidx.room.*
import com.example.data.model.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ZematoDao {

    // --- CART OPERATIONS ---
    @Query("SELECT * FROM cart_items")
    fun getCartItems(): Flow<List<CartItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCartItem(cartItem: CartItem)

    @Update
    suspend fun updateCartItem(cartItem: CartItem)

    @Delete
    suspend fun deleteCartItem(cartItem: CartItem)

    @Query("DELETE FROM cart_items")
    suspend fun clearCart()

    @Query("SELECT * FROM cart_items WHERE dishId = :dishId LIMIT 1")
    suspend fun getCartItemByDishId(dishId: String): CartItem?


    // --- FAVORITES OPERATIONS ---
    @Query("SELECT * FROM favorite_restaurants")
    fun getFavoriteRestaurants(): Flow<List<FavoriteRestaurant>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(fav: FavoriteRestaurant)

    @Delete
    suspend fun deleteFavorite(fav: FavoriteRestaurant)

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_restaurants WHERE restaurantId = :restaurantId)")
    fun isFavorite(restaurantId: String): Flow<Boolean>


    // --- TABLE BOOKINGS ---
    @Query("SELECT * FROM table_bookings ORDER BY id DESC")
    fun getTableBookings(): Flow<List<TableBooking>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTableBooking(booking: TableBooking)

    @Query("DELETE FROM table_bookings WHERE id = :bookingId")
    suspend fun cancelTableBooking(bookingId: Int)


    // --- ORDER HISTORY ---
    @Query("SELECT * FROM order_records ORDER BY timestamp DESC")
    fun getOrders(): Flow<List<OrderRecord>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrder(order: OrderRecord)
}

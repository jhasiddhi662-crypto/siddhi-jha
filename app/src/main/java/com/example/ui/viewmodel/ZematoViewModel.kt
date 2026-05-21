package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.model.*
import com.example.data.repository.ZematoRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ZematoViewModel(private val repository: ZematoRepository) : ViewModel() {

    // --- NAVIGATION / SCREEN FLOW STATES ---
    private val _currentTab = MutableStateFlow("Delivery") // "Delivery", "Dining", "Live", "Money"
    val currentTab: StateFlow<String> = _currentTab.asStateFlow()

    private val _selectedRestaurant = MutableStateFlow<Restaurant?>(null)
    val selectedRestaurant: StateFlow<Restaurant?> = _selectedRestaurant.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedFilter = MutableStateFlow("Sort") // "Sort", "Nearest", "Offers", "Rating 4.0+"
    val selectedFilter: StateFlow<String> = _selectedFilter.asStateFlow()

    // --- DATABASE REACTIVE STATES ----
    val cartItems: StateFlow<List<CartItem>> = repository.getCartItems()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favoriteRestaurants: StateFlow<List<FavoriteRestaurant>> = repository.getFavoriteRestaurants()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val bookings: StateFlow<List<TableBooking>> = repository.getBookings()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val orders: StateFlow<List<OrderRecord>> = repository.getOrders()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // --- SEARCH / FILTERING LOGIC ---
    val filteredRestaurants: StateFlow<List<Restaurant>> = combine(
        _searchQuery,
        _selectedFilter,
        favoriteRestaurants // Refresh list if favorite relation updates
    ) { query, filter, favs ->
        var list = repository.getRestaurants()

        // Apply text filter
        if (query.isNotEmpty()) {
            list = list.filter { r ->
                r.name.contains(query, ignoreCase = true) ||
                        r.cuisines.any { c -> c.contains(query, ignoreCase = true) } ||
                        r.menuItems.any { m -> m.name.contains(query, ignoreCase = true) }
            }
        }

        // Apply visual filter pills
        when (filter) {
            "Nearest" -> list = list.sortedBy { it.distanceKm }
            "Offers" -> list = list.filter { it.promoLabel != null }
            "Rating 4.0+" -> list = list.filter { it.rating >= 4.4 } // rating 4.4+
        }

        list
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), repository.getRestaurants())

    // --- ACTION DISPATCHERS ---
    fun selectTab(tab: String) {
        _currentTab.value = tab
    }

    fun selectRestaurant(restaurant: Restaurant?) {
        _selectedRestaurant.value = restaurant
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectFilter(filter: String) {
        // Toggle if same filter clicked
        if (_selectedFilter.value == filter) {
            _selectedFilter.value = "Sort"
        } else {
            _selectedFilter.value = filter
        }
    }

    // --- CART DISPATCHERS ---
    fun addMenuItemToCart(menuItem: MenuItem, restaurantId: String, restaurantName: String) {
        viewModelScope.launch {
            repository.addToCart(menuItem, restaurantId, restaurantName)
        }
    }

    fun removeMenuItemFromCart(dishId: String) {
        viewModelScope.launch {
            repository.removeFromCart(dishId)
        }
    }

    fun clearAllCart() {
        viewModelScope.launch {
            repository.clearCart()
        }
    }

    // --- FAVORITES DISPATCHERS ---
    fun toggleFavorite(restaurantId: String) {
        viewModelScope.launch {
            repository.toggleFavorite(restaurantId)
        }
    }

    fun isRestaurantFavorite(restaurantId: String): Flow<Boolean> {
        return repository.isFavorite(restaurantId)
    }

    // --- BOOKING DISPATCHERS ---
    fun bookTableReservation(
        restaurantId: String,
        restaurantName: String,
        date: String,
        time: String,
        guests: Int,
        userName: String,
        phone: String
    ) {
        viewModelScope.launch {
            repository.bookTable(restaurantId, restaurantName, date, time, guests, userName, phone)
        }
    }

    fun cancelTableBooking(bookingId: Int) {
        viewModelScope.launch {
            repository.cancelBooking(bookingId)
        }
    }

    // --- CHECKOUT DISPATCHERS ---
    fun processCheckout(restaurantName: String, sum: Double) {
        viewModelScope.launch {
            val items = cartItems.value
            if (items.isNotEmpty()) {
                val summary = items.joinToString(", ") { "${it.quantity}x ${it.dishName}" }
                repository.createOrder(restaurantName, summary, sum)
            }
        }
    }
}

// Custom Factory to initialize ViewModel with Repository
class ZematoViewModelFactory(private val repository: ZematoRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ZematoViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ZematoViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

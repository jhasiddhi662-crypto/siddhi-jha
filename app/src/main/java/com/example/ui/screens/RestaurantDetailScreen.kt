package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.model.MenuItem
import com.example.data.model.Restaurant
import com.example.ui.theme.*
import com.example.ui.viewmodel.ZematoViewModel

@Composable
fun RestaurantDetailScreen(
    viewModel: ZematoViewModel,
    restaurant: Restaurant,
    onBack: () -> Unit,
    onViewCart: () -> Unit,
    modifier: Modifier = Modifier
) {
    val cartItems by viewModel.cartItems.collectAsState()
    val isFav by viewModel.isRestaurantFavorite(restaurant.id).collectAsState(initial = false)

    var selectedCategorFilter by remember { mutableStateOf("All") } // "All", "Veg", "Non-Veg"

    val displayedItems = remember(selectedCategorFilter, restaurant.menuItems) {
        when (selectedCategorFilter) {
            "Veg" -> restaurant.menuItems.filter { it.category == "Veg" || it.category == "Dessert" }
            "Non-Veg" -> restaurant.menuItems.filter { it.category == "Non-Veg" }
            else -> restaurant.menuItems
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(EarthyBackground)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // --- TOP IMAGE BAR WITH BACK BUTTON ---
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            ) {
                AsyncImage(
                    model = restaurant.imageUrl,
                    contentDescription = restaurant.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                // Elegant translucent top scrim
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.3f))
                )

                // Actions toolbar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color.White.copy(alpha = 0.85f), CircleShape)
                            .testTag("detail_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = EarthyCharcoal,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    IconButton(
                        onClick = { viewModel.toggleFavorite(restaurant.id) },
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color.White.copy(alpha = 0.85f), CircleShape)
                            .testTag("detail_fav_toggle")
                    ) {
                        Icon(
                            imageVector = if (isFav) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Toggle Favorite",
                            tint = if (isFav) EarthyOrange else EarthyCharcoal,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                // Promo Badge (Bottom Right)
                if (restaurant.promoLabel != null) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(16.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(EarthyOrange)
                            .padding(horizontal = 10.dp, vertical = 5.dp)
                    ) {
                        Text(
                            text = restaurant.promoLabel,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp
                        )
                    }
                }
            }

            // --- RESTAURANT SUMMARY DETAIL BLOCK ---
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .offset(y = (-10).dp),
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = borderStateOf(WarmDivider)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = restaurant.name,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            color = EarthyCharcoal,
                            modifier = Modifier.weight(1f)
                        )

                        Card(
                            colors = CardDefaults.cardColors(containerColor = DarkGreen),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Text(
                                    text = restaurant.rating.toString(),
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp
                                )
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "Star",
                                    tint = Color.White,
                                    modifier = Modifier.size(12.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = restaurant.cuisines.joinToString(" • "),
                        color = WarmGrey,
                        fontSize = 13.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.AccessTime,
                                contentDescription = "Clock",
                                tint = EarthyOrange,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "${restaurant.deliveryTimeMins} mins",
                                color = EarthyCharcoal,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Navigation,
                                contentDescription = "Distance",
                                tint = EarthyGreen,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "${restaurant.distanceKm} km away",
                                color = EarthyCharcoal,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Text(
                            text = "₹${restaurant.averageCostForTwo} for two",
                            color = WarmGrey,
                            fontSize = 12.sp
                        )
                    }
                }
            }

            // --- MENU FILTER CHIPS ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val menuModes = listOf("All", "Veg/Dessert", "Non-Veg")
                menuModes.forEach { label ->
                    val value = if (label == "Veg/Dessert") "Veg" else label
                    val isSelected = selectedCategorFilter == value
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(14.dp))
                            .background(if (isSelected) EarthyOrange else SoftCream)
                            .border(1.dp, if (isSelected) EarthyOrange else WarmDivider, RoundedCornerShape(14.dp))
                            .clickable { selectedCategorFilter = value }
                            .padding(horizontal = 14.dp, vertical = 5.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = label,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) Color.White else EarthyCharcoal
                        )
                    }
                }
            }

            // --- DISHES LIST VIEW ---
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 120.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(displayedItems) { menuItem ->
                    val cartMatch = cartItems.find { it.dishId == menuItem.id }
                    val currentQty = cartMatch?.quantity ?: 0

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("menu_item_${menuItem.id}"),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        shape = RoundedCornerShape(16.dp),
                        border = borderStateOf(WarmDivider)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Dish text summary
                            Column(
                                modifier = Modifier.weight(1.3f)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    // Veg/Non-veg small tag
                                    Box(
                                        modifier = Modifier
                                            .size(16.dp)
                                            .border(
                                                1.dp,
                                                if (menuItem.category == "Veg" || menuItem.category == "Dessert") Color(0xFF2E7D32) else Color(0xFFC62828),
                                                RoundedCornerShape(3.dp)
                                            )
                                            .padding(2.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(8.dp)
                                                .clip(CircleShape)
                                                .background(if (menuItem.category == "Veg" || menuItem.category == "Dessert") Color(0xFF2E7D32) else Color(0xFFC62828))
                                        )
                                    }

                                    if (menuItem.isBestSeller) {
                                        Box(
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(4.dp))
                                                .background(EarthyOrange.copy(alpha = 0.12f))
                                                .padding(horizontal = 6.dp, vertical = 2.dp)
                                        ) {
                                            Text(
                                                text = "BESTSELLER",
                                                color = EarthyOrange,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 8.sp
                                            )
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = menuItem.name,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = EarthyCharcoal
                                )
                                Text(
                                    text = "₹${menuItem.price}",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = EarthyCharcoal
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = menuItem.description,
                                    color = WarmGrey,
                                    fontSize = 11.sp,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            // Dish asset graphic + add control
                            Box(
                                modifier = Modifier
                                    .size(105.dp),
                                contentAlignment = Alignment.BottomCenter
                            ) {
                                AsyncImage(
                                    model = menuItem.imageUrl,
                                    contentDescription = menuItem.name,
                                    modifier = Modifier
                                        .size(90.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .border(1.dp, SoftCream, RoundedCornerShape(12.dp)),
                                    contentScale = ContentScale.Crop
                                )

                                // Interactive Cart Quantity controller or Add Button overlay
                                if (currentQty > 0) {
                                    Row(
                                        modifier = Modifier
                                            .align(Alignment.BottomCenter)
                                            .clip(RoundedCornerShape(18.dp))
                                            .background(Color.White)
                                            .border(1.dp, EarthyOrange, RoundedCornerShape(18.dp))
                                            .width(82.dp)
                                            .height(32.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(24.dp)
                                                .clickable { viewModel.removeMenuItemFromCart(menuItem.id) }
                                                .testTag("qty_minus_${menuItem.id}"),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Remove,
                                                contentDescription = "Subtract",
                                                tint = EarthyOrange,
                                                modifier = Modifier.size(12.dp)
                                            )
                                        }

                                        Text(
                                            text = currentQty.toString(),
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 12.sp,
                                            color = EarthyCharcoal,
                                            modifier = Modifier.testTag("qty_val_${menuItem.id}")
                                        )

                                        Box(
                                            modifier = Modifier
                                                .size(24.dp)
                                                .clickable { viewModel.addMenuItemToCart(menuItem, restaurant.id, restaurant.name) }
                                                .testTag("qty_plus_${menuItem.id}"),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Add,
                                                contentDescription = "Add More",
                                                tint = EarthyOrange,
                                                modifier = Modifier.size(12.dp)
                                            )
                                        }
                                    }
                                } else {
                                    Button(
                                        onClick = { viewModel.addMenuItemToCart(menuItem, restaurant.id, restaurant.name) },
                                        modifier = Modifier
                                            .align(Alignment.BottomCenter)
                                            .width(82.dp)
                                            .height(34.dp)
                                            .testTag("add_item_btn_${menuItem.id}"),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Color.White,
                                            contentColor = EarthyOrange
                                        ),
                                        contentPadding = PaddingValues(0.dp),
                                        shape = RoundedCornerShape(18.dp),
                                        border = borderStateOf(EarthyOrange)
                                    ) {
                                        Text(
                                            text = "ADD",
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 11.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // --- HOVER FLOATING BOTTOM STRIP ---
        val restaurantCart = cartItems.filter { it.restaurantId == restaurant.id }
        val cartCount = restaurantCart.sumOf { it.quantity }
        val cartTotal = restaurantCart.sumOf { it.price * it.quantity }

        AnimatedVisibility(
            visible = cartCount > 0,
            enter = slideInVertically(initialOffsetY = { it }),
            exit = slideOutVertically(targetOffsetY = { it }),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .clickable { onViewCart() }
                    .testTag("floating_cart_bar"),
                colors = CardDefaults.cardColors(containerColor = EarthyOrange),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = cartCount.toString(),
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }
                        Text(
                            text = "Item${if (cartCount > 1) "s" else ""} added • ₹$cartTotal",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "View Cart",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                        Icon(
                            imageVector = Icons.Default.ArrowForward,
                            contentDescription = "Go",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}

package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.data.model.Restaurant
import com.example.ui.theme.*
import com.example.ui.viewmodel.ZematoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeliveryScreen(
    viewModel: ZematoViewModel,
    modifier: Modifier = Modifier
) {
    val restaurants by viewModel.filteredRestaurants.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedFilter by viewModel.selectedFilter.collectAsState()
    val favoriteList by viewModel.favoriteRestaurants.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(EarthyBackground)
    ) {
        // --- HEADER: LOCATION & PROFILE ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(EarthyOrange.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Place,
                        contentDescription = "Location Pin",
                        tint = EarthyOrange,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Home",
                            fontWeight = FontWeight.Bold,
                            color = EarthyCharcoal,
                            fontSize = 15.sp
                        )
                        Icon(
                            imageVector = Icons.Default.KeyboardArrowDown,
                            contentDescription = "Select Location",
                            tint = EarthyCharcoal,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Text(
                        text = "124, Green Park, New Delhi",
                        fontSize = 12.sp,
                        color = WarmGrey,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.width(160.dp)
                    )
                }
            }

            // Mock profile thumbnail with dynamic orange frame
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .border(2.dp, EarthyOrange, CircleShape)
                    .padding(2.dp)
                    .clip(CircleShape)
                    .background(MutedGrey.copy(alpha = 0.5f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Profile Thumbnail",
                    tint = WarmGrey,
                    modifier = Modifier.size(24.dp)
                )
            }
        }

        // --- SEARCH INPUT BAR ---
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { viewModel.updateSearchQuery(it) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp)
                .testTag("search_bar_input"),
            placeholder = {
                Text(
                    text = "Restaurant name, cuisine, or a dish",
                    color = MutedGrey,
                    fontSize = 14.sp
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search Icon",
                    tint = EarthyOrange
                )
            },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { viewModel.updateSearchQuery("") }) {
                        Icon(
                            imageVector = Icons.Default.Clear,
                            contentDescription = "Clear Search",
                            tint = WarmGrey
                        )
                    }
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = EarthyOrange,
                unfocusedBorderColor = WarmDivider,
                focusedTextColor = EarthyCharcoal,
                unfocusedTextColor = EarthyCharcoal
            ),
            shape = RoundedCornerShape(28.dp),
            singleLine = true
        )

        // --- QUICK FILTER ROWS ---
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val filterChips = listOf(
                "Nearest" to "Nearest",
                "Great Offers" to "Offers",
                "Rating 4.0+" to "Rating 4.0+"
            )

            item {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(if (selectedFilter == "Sort") EarthyOrange else Color.White)
                        .border(1.dp, if (selectedFilter == "Sort") EarthyOrange else WarmDivider, RoundedCornerShape(16.dp))
                        .clickable { viewModel.selectFilter("Sort") }
                        .padding(horizontal = 14.dp, vertical = 6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Tune,
                            contentDescription = "Sort Icon",
                            tint = if (selectedFilter == "Sort") Color.White else EarthyCharcoal,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "Sort",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = if (selectedFilter == "Sort") Color.White else EarthyCharcoal
                        )
                    }
                }
            }

            items(filterChips) { (label, value) ->
                val isSelected = selectedFilter == value
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(if (isSelected) EarthyOrange else Color.White)
                        .border(1.dp, if (isSelected) EarthyOrange else WarmDivider, RoundedCornerShape(16.dp))
                        .clickable { viewModel.selectFilter(value) }
                        .padding(horizontal = 14.dp, vertical = 6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = if (isSelected) Color.White else EarthyCharcoal
                    )
                }
            }
        }

        // --- MAIN FEED CODES ---
        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 100.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Hero Harvest Sale Banner
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(130.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(EarthyGreen)
                        .padding(20.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Row(
                        modifier = Modifier.fillMaxSize(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "Organic & Fresh",
                                fontSize = 21.sp,
                                fontWeight = FontWeight.Bold,
                                fontStyle = FontStyle.Italic,
                                color = Color.White,
                                fontFamily = FontFamily.Serif
                            )
                            Text(
                                text = "Harvest Sale",
                                fontSize = 21.sp,
                                fontWeight = FontWeight.Bold,
                                fontStyle = FontStyle.Italic,
                                color = Color.White,
                                fontFamily = FontFamily.Serif
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color.White.copy(alpha = 0.2f))
                                    .padding(horizontal = 8.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text = "UP TO 50% OFF",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }

                        // Right circular decoration representing standard harvest shapes
                        Box(
                            modifier = Modifier
                                .size(80.dp)
                                .clip(CircleShape)
                                .background(LeafGreen.copy(alpha = 0.4f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Eco,
                                contentDescription = "Eco Leaf",
                                tint = Color.White.copy(alpha = 0.35f),
                                modifier = Modifier.size(44.dp)
                            )
                        }
                    }
                }
            }

            // Section Headline
            item {
                Text(
                    text = "Recommended Restaurants for You",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = EarthyCharcoal
                )
            }

            if (restaurants.isEmpty()) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 40.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.SearchOff,
                            contentDescription = "No results",
                            tint = WarmGrey,
                            modifier = Modifier.size(56.dp)
                        )
                        Text(
                            text = "No restaurants match your filters.",
                            fontWeight = FontWeight.Medium,
                            color = EarthyCharcoal,
                            fontSize = 14.sp
                        )
                        Text(
                            text = "Try clearing search or filters.",
                            color = WarmGrey,
                            fontSize = 12.sp
                        )
                    }
                }
            }

            items(restaurants) { restaurant ->
                val isFav = favoriteList.any { it.restaurantId == restaurant.id }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.selectRestaurant(restaurant) }
                        .testTag("restaurant_card_${restaurant.id}"),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(20.dp),
                    border = borderStateOf(WarmDivider)
                ) {
                    Column {
                        // Card Image Header with Overlays
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(140.dp)
                        ) {
                            AsyncImage(
                                model = restaurant.imageUrl,
                                contentDescription = restaurant.name,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )

                            // Promo Label overlay (Bottom Left)
                            if (restaurant.promoLabel != null) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.BottomStart)
                                        .padding(10.dp)
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(EarthyOrange)
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = restaurant.promoLabel,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 10.sp
                                    )
                                }
                            }

                            // Favorite Button (Top Right)
                            IconButton(
                                onClick = { viewModel.toggleFavorite(restaurant.id) },
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(8.dp)
                                    .size(36.dp)
                                    .background(Color.White.copy(alpha = 0.9f), CircleShape)
                                    .testTag("fav_button_${restaurant.id}")
                            ) {
                                Icon(
                                    imageVector = if (isFav) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                    contentDescription = "Favorite Toggle",
                                    tint = if (isFav) EarthyOrange else WarmGrey,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }

                        // Info Section below image
                        Column(
                            modifier = Modifier.padding(14.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Top
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        text = restaurant.name,
                                        fontWeight = FontWeight.Bold,
                                        color = EarthyCharcoal,
                                        fontSize = 16.sp
                                    )
                                    Text(
                                        text = restaurant.cuisines.joinToString(" • "),
                                        color = WarmGrey,
                                        fontSize = 12.sp,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }

                                // Green Rating Box
                                Card(
                                    colors = CardDefaults.cardColors(containerColor = DarkGreen),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                                    ) {
                                        Text(
                                            text = restaurant.rating.toString(),
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 11.sp
                                        )
                                        Icon(
                                            imageVector = Icons.Default.Star,
                                            contentDescription = "Star",
                                            tint = Color.White,
                                            modifier = Modifier.size(10.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))
                            Divider(color = SoftCream, thickness = 1.dp)
                            Spacer(modifier = Modifier.height(10.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.AccessTime,
                                        contentDescription = "Time Estimator",
                                        tint = EarthyOrange,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Text(
                                        text = "${restaurant.deliveryTimeMins} mins • ${restaurant.distanceKm} km",
                                        color = WarmGrey,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }

                                Text(
                                    text = "₹${restaurant.averageCostForTwo / 2} for one",
                                    color = EarthyCharcoal,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// Inline Helper for border state drawing matching beautiful natural theme
@Stable
fun borderStateOf(color: Color) = androidx.compose.foundation.BorderStroke(1.dp, color)
